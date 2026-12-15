package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223480
 * @author Gregory Morse
 */
public class A223480 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223480() {
    super(petersen(10, 2), -1, true);
  }
}
