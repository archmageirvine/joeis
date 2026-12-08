package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.a083.A083140;

/**
 * Random access to the rows of the Eratosthenes sieve array.
 * @author Gregory Morse
 */
public final class EratosthenesSieveArray {

  private final A083140 mSieve = new A083140();
  private final Map<Integer, List<Z>> mRows = new HashMap<>();

  /**
   * Retrieve the specified entry, extending only the requested row.
   * @param row one-based index of the smallest prime factor
   * @param column one-based rank within the row
   * @return the entry
   */
  public Z a(final int row, final int column) {
    final List<Z> terms = mRows.computeIfAbsent(row, r -> new ArrayList<>());
    while (terms.size() < column) {
      terms.add(mSieve.t(row - 1));
    }
    return terms.get(column - 1);
  }
}
