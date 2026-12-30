package irvine.oeis.a091;

import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A091609 Column 6 of triangle A091602.
 * @author Gregory Morse
 */
public class A091609 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A091609() {
    super(6, new A091602(), 6);
  }
}
