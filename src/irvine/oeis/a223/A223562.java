package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223562
 * @author Gregory Morse
 */
public class A223562 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223562() {
    super(petersen(3, 1), -7, true);
  }
}
