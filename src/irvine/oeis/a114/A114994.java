package irvine.oeis.a114;

import irvine.oeis.FilterNumberSequence;

/**
 * A114994 Numbers whose binary representation has monotonically decreasing sizes of groups of zeros (including zero-length groups between adjacent ones).
 * @author Gregory Morse
 */
public class A114994 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A114994() {
    super(0, 0, k -> {
      long n = k;
      int previous = 0;
      while (n != 0) {
        final int zeros = Long.numberOfTrailingZeros(n);
        if (zeros < previous) {
          return false;
        }
        previous = zeros;
        n = (n >>> zeros) >>> 1;
      }
      return true;
    });
  }
}
