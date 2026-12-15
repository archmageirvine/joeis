package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223686
 * @author Gregory Morse
 */
public class A223686 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223686() {
    super(petersen(8, 2), 0, false);
  }
}
