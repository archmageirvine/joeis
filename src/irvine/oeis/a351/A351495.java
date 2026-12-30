package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A351495 a(1) = 1, for n &gt; 1, a(n) is the smallest positive number that has not yet appeared that is a multiple of the smallest prime that does not divide a(n-1).
 * @author Gregory Morse
 */
public class A351495 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A351495() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(firstMissingPrime(j));
  }
}
