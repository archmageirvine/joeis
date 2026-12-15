package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223692
 * @author Gregory Morse
 */
public class A223692 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223692() {
    super(petersen(8, 2), -1, false);
  }
}
