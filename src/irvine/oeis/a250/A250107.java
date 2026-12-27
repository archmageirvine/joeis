package irvine.oeis.a250;

import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A250107 Column 3 of triangle in A250104 (or A124323).
 * @author Gregory Morse
 */
public class A250107 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A250107() {
    super(3, new A250104(), 3);
  }
}
