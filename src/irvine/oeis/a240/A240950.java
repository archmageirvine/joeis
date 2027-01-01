package irvine.oeis.a240;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003285;

/**
 * A240950 Numbers k such that the continued fraction for sqrt(k) has odd period, omitting those values of k of the form m^2+1.
 * @author Gregory Morse
 */
public class A240950 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A240950() {
    super(1, 1, new A003285(), v -> v.isOdd() && !v.isOne());
  }
}
