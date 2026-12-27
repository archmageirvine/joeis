package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A109829 Number of distinct prime factors of 149 - (n-th prime power less than 149).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A109829 extends FiniteSequence {

  /** Construct the sequence. */
  public A109829() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k < 149; ++k) {
      if (Functions.OMEGA.i(k) <= 1) {
        add(Functions.OMEGA.z(149 - k));
      }
    }
  }
}
