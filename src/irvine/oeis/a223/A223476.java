package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223476
 * @author Gregory Morse
 */
public class A223476 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223476() {
    super(petersen(10, 2), 0, true);
  }
}
