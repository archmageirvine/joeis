package irvine.oeis.a383;

import irvine.oeis.base.DigitPairWalk;

/**
 * A383062 Nonnegative integers such that every odd digit except the leftmost is immediately preceded by a smaller digit.
 * @author Gregory Morse
 */
public class A383062 extends DigitPairWalk {

  /** Construct the sequence. */
  public A383062() {
    super(1, true, (a, b) -> (b & 1) == 0 || a < b);
  }
}
