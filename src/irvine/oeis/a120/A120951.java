package irvine.oeis.a120;

import irvine.oeis.a047.A047701;

/**
 * A120951 Numbers that are not the sum of 5 distinct nonzero squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A120951 extends A047701 {

  /** Construct the sequence. */
  public A120951() {
    super(5, true, false, 245); // Bateman, Hildebrand and Purdy.
  }
}
