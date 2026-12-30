package irvine.oeis.a228;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A228090 Numbers k for which a sum k + bitcount(k) cannot be obtained as a sum k2 + bitcount(k2) for any other k2&lt;&gt;k . Here bitcount(k) (A000120) gives the number of 1's in binary representation of nonnegative integer k.
 * @author Gregory Morse
 */
public class A228090 extends FilterSequence {

  /** Construct the sequence. */
  public A228090() {
    super(1, new A001477(), k -> {
      final long n = k.longValueExact();
      final long sum = Math.addExact(n, k.bitCount());
      return A228086.preimage(sum, true) == n && A228086.preimage(sum, false) == n;
    });
  }
}
