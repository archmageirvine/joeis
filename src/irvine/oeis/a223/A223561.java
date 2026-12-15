package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223561
 * @author Gregory Morse
 */
public class A223561 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223561() {
    super(petersen(3, 1), -6, true);
  }
}
