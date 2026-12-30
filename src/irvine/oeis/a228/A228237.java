package irvine.oeis.a228;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A228237 Numbers n for which there exists such a natural number k &gt; n that k + bitcount(k) = n + bitcount(n), where bitcount(k) (A000120) gives the number of 1's in binary representation of nonnegative integer k.
 * @author Gregory Morse
 */
public class A228237 extends FilterSequence {

  /** Construct the sequence. */
  public A228237() {
    super(1, new A001477(), k -> {
      final long n = k.longValueExact();
      final long sum = Math.addExact(n, k.bitCount());
      return A228086.preimage(sum, false) > n;
    });
  }
}
