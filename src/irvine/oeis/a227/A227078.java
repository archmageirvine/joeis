package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a215.A215795;

/**
 * A227078 The Ramanujan-Nagell squares: A038198(n)^2.
 * @author Georg Fischer, Gregory Morse
 */
public class A227078 extends FiniteSequence {

  /** Construct the sequence. */
  public A227078() {
    super(0, FINITE, new Z[0]);
    for (final Z k : new A215795().getInitTerms()) {
      add(Z.ONE.shiftLeft(k.intValueExact() + 3).subtract(7));
    }
  }
}
