package irvine.oeis.a336;

import irvine.oeis.a102.A102712;

/**
 * A336875 Number of parts, counted without multiplicity, in all compositions of n.
 * @author Gregory Morse
 */
public class A336875 extends A102712 {

  /** Construct the sequence. */
  public A336875() {
    super(0, true);
  }

  @Override
  protected long weight(final int k) {
    return 1;
  }
}
