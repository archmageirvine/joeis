package irvine.oeis.a371;

import irvine.oeis.gf.EgfSequence;

/**
 * A371460 Binomial transform of A355409.
 * @author Georg Fischer
 */
public class A371460 extends EgfSequence {

  /** Construct the sequence. */
  public A371460() {
    super(0, "exp(x)/((1+exp((2*x)))-exp((3*x)))");
  }
}
