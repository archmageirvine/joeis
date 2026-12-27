package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A332107 Numbers that are not the sum of seven (7) positive cubes.
 * @author Georg Fischer, Gregory Morse
 */
public class A332107 extends FiniteSequence {

  A332107(final int cubes) {
    super(1, FINITE, new Z[0]);
    // Benfield and Lippard: for 7 through 11 positive cubes all exceptions are below 2500.
    final int limit = 2500;
    Z sums = Z.ONE;
    for (int k = 0; k < cubes; ++k) {
      Z next = Z.ZERO;
      for (int j = 1; j * j * j < limit; ++j) {
        next = next.or(sums.shiftLeft(j * j * j));
      }
      sums = next;
    }
    for (int k = 1; k < limit; ++k) {
      if (!sums.testBit(k)) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A332107() {
    this(7);
  }
}
