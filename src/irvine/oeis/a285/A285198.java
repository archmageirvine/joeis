package irvine.oeis.a285;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A285198 Binomial coefficients C(9,n).
 * @author Georg Fischer, Gregory Morse
 */
public class A285198 extends FiniteSequence {

  /** Construct the sequence. */
  public A285198() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 9; ++n) {
      add(Binomial.binomial(9, n));
    }
  }
}
