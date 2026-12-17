package irvine.oeis.a341;

import irvine.oeis.gf.EgfSequence;

/**
 * A341728 Column 1 of A341725.
 * @author Georg Fischer
 */
public class A341728 extends EgfSequence {

  /** Construct the sequence. */
  public A341728() {
    super(1, "(x*exp(x))/(1-((2*x^0)*sinh(x)))");
  }
}
