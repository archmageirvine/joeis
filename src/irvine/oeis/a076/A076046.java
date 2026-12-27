package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a215.A215795;

/**
 * A076046 Ramanujan-Nagell numbers: the triangular numbers (of the form a*(a+1)/2) which are also of the form 2^b - 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A076046 extends FiniteSequence {

  /** Construct the sequence. */
  public A076046() {
    super(1, FINITE, new Z[0]);
    for (final Z k : new A215795().getInitTerms()) {
      add(Z.ONE.shiftLeft(k.intValueExact()).subtract(1));
    }
  }
}
