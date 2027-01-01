package irvine.oeis.a182;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A182854 Integers whose prime signature a) contains at least two distinct numbers, and b) contains no number that occurs less often than any other number.
 * @author Gregory Morse
 */
public class A182854 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A182854() {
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
        if (prev != 0 && count != prev) {
          return false;
        }
        prev = count;
      }
      return prev < e.length;
    });
  }
}
