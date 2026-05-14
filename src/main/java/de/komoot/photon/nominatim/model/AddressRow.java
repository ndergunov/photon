package de.komoot.photon.nominatim.model;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Set;

/**
 * Representation of an address as returned by Nominatim's get_addressdata PL/pgSQL function.
 */
@NullMarked
public class AddressRow {
    private final NameMap name;
    private final ContextMap context;
    @Nullable private final AddressType addressType;
    @Nullable private final String katotth;

    private AddressRow(NameMap name, ContextMap context, @Nullable AddressType addressType,
                       @Nullable String katotth) {
        this.name = name;
        this.context = context;
        this.addressType = addressType;
        this.katotth = katotth;
    }

    public static AddressRow make(Map<String, String> name, String osmKey, String osmValue,
                                  AddressType addressType, Set<String> languages) {
        return make(name, osmKey, osmValue, addressType, languages, null);
    }

    public static AddressRow make(Map<String, String> name, String osmKey, String osmValue,
                                  AddressType addressType, Set<String> languages,
                                  @Nullable String katotth) {
        ContextMap context = new ContextMap();

        // Makes US state abbreviations searchable.
        context.addName("default", name.get("ISO3166-2"));

        return new AddressRow(
                NameMap.makeForPlace(name, languages),
                context,
                addressType,
                katotth);
    }

    @Nullable
    public AddressType getAddressType() {
        return addressType;
    }

    public NameMap getName() {
        return this.name;
    }

    public ContextMap getContext() {
        return context;
    }

    @Nullable
    public String getKatotth() {
        return katotth;
    }
}
