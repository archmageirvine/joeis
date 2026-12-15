package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223698
 * @author Gregory Morse
 */
public class A223698 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223698() {
    super(petersen(8, 2), -7, false);
  }
}
