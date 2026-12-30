package irvine.oeis.a268;

import irvine.oeis.RunningCountSequence;

/**
 * A268680 Least monotonic left inverse of A268678.
 * @author Gregory Morse
 */
public class A268680 extends RunningCountSequence {

  /** Construct the sequence. */
  public A268680() {
    super(0, () -> new A268678().skip(1));
  }
}
