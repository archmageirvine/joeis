package irvine.oeis.a035;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A035293 Fourier coefficients of T_6.
 * @author Sean A. Irvine
 */
public class A035293 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A035293() {
    super(-1, "A004009(x)^2/A010815(x)^24");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n + 1;
  }
}
