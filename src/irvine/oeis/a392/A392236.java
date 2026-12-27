package irvine.oeis.a392;

import irvine.oeis.FilterNumberSequence;

/**
 * A392236 Positions of zeros in A309983.
 * @author Gregory Morse
 */
public class A392236 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A392236() {
    super(1, 1, n -> {
      int sum = 0;
      int k = 0;
      for (long m = n; m != 0; m >>>= 1) {
        sum += (m & 1) == 0 ? -k : k;
        ++k;
      }
      return sum == 0;
    });
  }
}
