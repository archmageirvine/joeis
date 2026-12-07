package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a336.A336957;

/**
 * A338062 Numbers k such that the Enots Wolley sequence A336957(k) is odd.
 * @author Gregory Morse
 */
public class A338062 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338062() {
    super(1, 1, new A336957(), ODD);
  }
}
