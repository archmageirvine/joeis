package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A369272 a(1) = 1; for n &gt; 1, a(n) is the smallest positive number that has not yet appeared that is a multiple of the smallest prime that does not divide n*a(n-1).
 * @author Gregory Morse
 */
public class A369272 extends LeastUnusedMultipleSequence {

  private long mN = 1;

  /** Construct the sequence. */
  public A369272() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(firstMissingPrime(j.multiply(++mN)));
  }
}
