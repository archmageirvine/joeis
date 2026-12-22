package irvine.oeis.a333;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A333778 Fixed points of A333776.
 * @author Gregory Morse
 */
public class A333778 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A333778() {
    super(1, new A333776(), 0);
  }
}
