package io.syphenlm12.chatapplication.database;


import java.util.Map;
import java.util.Optional;
import lombok.Getter;

public class CacheAccessCommands<K, V> {

  @Getter
  private final Map<K, V> store;

  public CacheAccessCommands(Map<K, V> store) {
    this.store = store;
  }

  public void put(K key, V value) {
    store.put(key, value);
  }

  public Optional<V> get(K key) {
    if (!store.containsKey(key)) {
      return Optional.empty();
    }
    return Optional.of(store.get(key));
  }

  public void clear() {
    store.clear();
  }
}
