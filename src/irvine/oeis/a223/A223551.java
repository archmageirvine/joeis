package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223551
 * @author Gregory Morse
 */
public class A223551 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223551() {
    super(petersen(3, 1), 0, true);
  }
}
