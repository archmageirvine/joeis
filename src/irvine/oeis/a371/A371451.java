package irvine.oeis.a371;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A371451 Number of connected components of the binary indices of the prime indices of n.
 * @author Gregory Morse
 */
public class A371451 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A371451() {
    super(1, p -> {
      final int[] components = new int[p.length];
      int size = 0;
      for (final int index : p) {
        int mask = index;
        for (int j = size - 1; j >= 0; --j) {
          if ((components[j] & mask) != 0) {
            mask |= components[j];
            components[j] = components[--size];
          }
        }
        components[size++] = mask;
      }
      return size;
    });
  }
}
