package irvine.oeis.a269;

import irvine.oeis.RunningCountSequence;

/**
 * A269862 Least monotonic left inverse of A269861.
 * @author Gregory Morse
 */
public class A269862 extends RunningCountSequence {

  /** Construct the sequence. */
  public A269862() {
    super(1, () -> new A269861());
  }
}
