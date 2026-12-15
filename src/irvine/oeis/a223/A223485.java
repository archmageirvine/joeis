package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223485
 * @author Gregory Morse
 */
public class A223485 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223485() {
    super(petersen(10, 2), -7, true);
  }
}
