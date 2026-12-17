package irvine.oeis.a281;

import irvine.oeis.gf.EgfSequence;

/**
 * A281231 Exponential transform of the tetrahedral numbers (A000292).
 * @author Georg Fischer
 */
public class A281231 extends EgfSequence {

  /** Construct the sequence. */
  public A281231() {
    super(0, "exp(exp(x)*x*(1+x+x^2/6))");
  }
}
