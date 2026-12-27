package irvine.oeis.a250;

import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A250105 Column 1 of triangle in A250104 (or A124323).
 * @author Gregory Morse
 */
public class A250105 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A250105() {
    super(1, new A250104(), 1);
  }
}
