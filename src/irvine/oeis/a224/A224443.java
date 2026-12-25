package irvine.oeis.a224;

import irvine.oeis.recur.ThreeSquareThreshold;

/**
 * A224443 Numbers that are the sum of three squares (square 0 allowed) in exactly three ways.
 * @author Gregory Morse
 */
public class A224443 extends ThreeSquareThreshold {
  /** Construct the sequence. */
  public A224443() {
    super(3, true);
  }
}
