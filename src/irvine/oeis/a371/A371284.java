package irvine.oeis.a371;

import irvine.oeis.PartitionDivisorCounts;

/**
 * A371284 Number of integer partitions of n whose distinct parts form the set of divisors of some number.
 * @author Gregory Morse
 */
public class A371284 extends PartitionDivisorCounts {

  /** Construct the sequence. */
  public A371284() {
    super(0, false, p -> {
      for (final int v : p) {
        if (p[0] % v != 0) {
          return false;
        }
      }
      return closed(p);
    });
  }
}
