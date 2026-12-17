package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A118629 Number of n-digit integers with decimal digits in increasing order.
 * @author Georg Fischer, Gregory Morse
 */
public class A118629 extends FiniteSequence {

  /** Construct the sequence. */
  public A118629() {
    super(1, FINITE, new Z[0]);
    add(Z.TEN);
    for (int n = 2; n <= 9; ++n) {
      add(Functions.BINOMIAL.z(9, n));
    }
  }
}
