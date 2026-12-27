package irvine.oeis.a361;

import irvine.oeis.LeastLambdaSequence;

/**
 * A361944 a(n) is the least k &gt; 0 such that the binary expansion of k*n is an abelian square (A272653).
 * @author Gregory Morse
 */
public class A361944 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A361944() {
    super(1, (n, k) -> {
      final long m = (long) n * k;
      final int len = Long.SIZE - Long.numberOfLeadingZeros(m);
      return (len & 1) == 0 && Long.bitCount(m) == 2 * Long.bitCount(m >>> (len / 2));
    }, 1, ONE);
  }
}
