package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223556
 * @author Gregory Morse
 */
public class A223556 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223556() {
    super(petersen(3, 1), -1, true);
  }
}
