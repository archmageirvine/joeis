package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A350059 Numbers k such that 3k and 4k have the same number of divisors.
 * @author Gregory Morse
 */
public class A350059 extends FilterSequence {

  /** Construct the sequence. */
  public A350059() {
    super(1, new A000027(), n -> {
      final int twos = n.getLowestSetBit();
      int threes = 0;
      Z m = n;
      while (m.mod(3) == 0) {
        ++threes;
        m = m.divide(3);
      }
      return twos == 2 * threes + 1;
    });
  }
}
