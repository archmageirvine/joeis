package irvine.oeis.a129;

import irvine.oeis.gf.EgfSequence;

/**
 * A129329 Fourth column of PE^3.
 * @author Georg Fischer
 */
public class A129329 extends EgfSequence {

  /** Construct the sequence. */
  public A129329() {
    super(0, "(x^3/6)*exp(3*(exp(x)-1))");
  }
}
