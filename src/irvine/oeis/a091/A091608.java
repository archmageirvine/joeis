package irvine.oeis.a091;

import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A091608 Column 5 of triangle A091602.
 * @author Gregory Morse
 */
public class A091608 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A091608() {
    super(5, new A091602(), 5);
  }
}
