package irvine.oeis.a218;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003658;

/**
 * A218160 Fundamental discriminants of real quadratic number fields with class number 10.
 * @author Gregory Morse
 */
public class A218160 extends FilterSequence {

  /** Construct the sequence. */
  public A218160() {
    super(1, new A003658().skip(), d -> RealQuadraticClassNumber.count(d.intValueExact(), false) == 10);
  }
}
