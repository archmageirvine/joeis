package irvine.oeis.a376;

import irvine.oeis.FilterNumberSequence;

/**
 * A376424 Nonnegative numbers m such that the run lengths in binary expansion of m, say (r_1, ..., r_k), satisfy r_1 + ... + r_i &lt;&gt; r_j + ... + r_k for any i in the interval 1..k-1 and j in the interval 2..k.
 * @author Gregory Morse
 */
public class A376424 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A376424() {
    super(1, 0, n -> {
      final int bits = Long.SIZE - Long.numberOfLeadingZeros(n);
      final long cuts = (n ^ (n >>> 1)) & ~Long.highestOneBit(n);
      return (cuts & (Long.reverse(cuts) >>> (Long.SIZE - bits + 1))) == 0;
    });
  }
}
