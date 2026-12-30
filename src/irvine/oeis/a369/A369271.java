package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A369271 The smallest positive number that has not yet appeared that is a multiple of the smallest prime that does not divide n.
 * @author Gregory Morse
 */
public class A369271 extends LeastUnusedMultipleSequence {

  private long mN = 0;

  /** Construct the sequence. */
  public A369271() {
    super(0);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(firstMissingPrime(Z.valueOf(++mN)));
  }
}
