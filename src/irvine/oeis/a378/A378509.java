package irvine.oeis.a378;

import irvine.math.group.TotientPreimages;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002202;

/**
 * A378509 Totient numbers k for which there is no solution to the equation phi(phi(x)) = k.
 * @author Gregory Morse
 */
public class A378509 extends FilterSequence {

  /** Construct the sequence. */
  public A378509() {
    super(1, new A002202(), n -> !TotientPreimages.isDoubleTotient(n));
  }
}
