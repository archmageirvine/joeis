package irvine.oeis.a035;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A035281 Fourier coefficients of T_4.
 * @author Sean A. Irvine
 */
public class A035281 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A035281() {
    super(-1, "A004009(x)*A013973(x)/A010815(x)^24");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n + 1;
  }
}
