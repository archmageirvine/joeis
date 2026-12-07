package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a336.A336957;

/**
 * A338064 Numbers k such that the Enots Wolley sequence A336957(k) is even.
 * @author Gregory Morse
 */
public class A338064 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338064() {
    super(1, 1, new A336957(), EVEN);
  }
}
