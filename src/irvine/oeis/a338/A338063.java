package irvine.oeis.a338;

import irvine.oeis.FilterSequence;
import irvine.oeis.a336.A336957;

/**
 * A338063 Odd terms in A336957 in order of appearance.
 * @author Gregory Morse
 */
public class A338063 extends FilterSequence {

  /** Construct the sequence. */
  public A338063() {
    super(1, new A336957(), ODD);
  }
}
