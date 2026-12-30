package irvine.oeis.a094;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003658;

/**
 * A094614 Fundamental discriminants of real quadratic number fields with class number 5.
 * @author Gregory Morse
 */
public class A094614 extends FilterSequence {

  /** Construct the sequence. */
  public A094614() {
    super(1, new A003658().skip(), d -> RealQuadraticClassNumber.count(d.intValueExact(), false) == 5);
  }
}
