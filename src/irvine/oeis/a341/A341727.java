package irvine.oeis.a341;

import irvine.oeis.gf.EgfSequence;

/**
 * A341727 Column 1 of A341724.
 * @author Georg Fischer
 */
public class A341727 extends EgfSequence {

  /** Construct the sequence. */
  public A341727() {
    super(1, "x/(1+((2*x^0)*sinh(x)))");
  }
}
