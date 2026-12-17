package irvine.oeis.a372;

import irvine.oeis.gf.EgfSequence;

/**
 * A372738 Binomial transform of A369795.
 * @author Georg Fischer
 */
public class A372738 extends EgfSequence {

  /** Construct the sequence. */
  public A372738() {
    super(0, "exp((2*x))/((1+exp(x))-exp((3*x)))");
  }
}
