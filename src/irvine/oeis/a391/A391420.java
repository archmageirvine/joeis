package irvine.oeis.a391;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003658;

/**
 * A391420 Discriminants of real quadratic fields with form class number 2.
 * @author Gregory Morse
 */
public class A391420 extends FilterSequence {

  /** Construct the sequence. */
  public A391420() {
    super(1, new A003658().skip(), d -> RealQuadraticClassNumber.count(d.intValueExact(), true) == 2);
  }
}
