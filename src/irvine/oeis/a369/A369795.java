package irvine.oeis.a369;

import irvine.oeis.gf.EgfSequence;

/**
 * A369795 Binomial transform of A355408.
 * @author Georg Fischer
 */
public class A369795 extends EgfSequence {

  /** Construct the sequence. */
  public A369795() {
    super(0, "exp(x)/((1+exp(x))-exp((3*x)))");
  }
}
