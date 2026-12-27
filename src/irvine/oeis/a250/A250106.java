package irvine.oeis.a250;

import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A250106 Column 2 of triangle in A250104 (or A124323).
 * @author Gregory Morse
 */
public class A250106 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A250106() {
    super(2, new A250104(), 2);
  }
}
