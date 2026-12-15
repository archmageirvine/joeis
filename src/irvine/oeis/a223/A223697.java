package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223697
 * @author Gregory Morse
 */
public class A223697 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223697() {
    super(petersen(8, 2), -6, false);
  }
}
