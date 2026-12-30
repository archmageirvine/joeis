package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A361825 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that is a multiple of the smallest prime that does not divide a(n-2) + a(n-1).
 * @author Gregory Morse
 */
public class A361825 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A361825() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(firstMissingPrime(i.add(j)));
  }
}
