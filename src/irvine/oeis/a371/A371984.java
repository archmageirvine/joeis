package irvine.oeis.a371;

import irvine.oeis.gf.EgfSequence;

/**
 * A371984 Binomial transform of A371460.
 * @author Georg Fischer
 */
public class A371984 extends EgfSequence {

  /** Construct the sequence. */
  public A371984() {
    super(0, "exp((2*x))/((1+exp((2*x)))-exp((3*x)))");
  }
}
