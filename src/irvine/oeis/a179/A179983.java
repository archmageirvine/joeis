package irvine.oeis.a179;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A179983 Positive integers m such that, if k appears in m's prime signature, k-1 appears at least as often as k (for any integer k &gt; 1).
 * @author Gregory Morse
 */
public class A179983 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A179983() {
    super(e -> {
      int prev = 0;
      int i = 0;
      while (i < e.length) {
        final int start = i;
        final int k = e[i++];
        while (i < e.length && e[i] == k) {
          ++i;
        }
        final int count = i - start;
        if (count < prev || (i < e.length && e[i] != k - 1)) {
          return false;
        }
        prev = count;
      }
      return e.length == 0 || e[e.length - 1] == 1;
    });
  }
}
