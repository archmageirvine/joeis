package irvine.oeis.a341;

import irvine.oeis.FilterNumberSequence;

/**
 * A341242 Numbers whose binary representation encodes a subset S of the natural numbers such that the XOR of the binary representations of all s in S gives 0.
 * @author Gregory Morse
 */
public class A341242 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A341242() {
    super(1, 0, k -> {
      long n = k;
      int xor = 0;
      while (n != 0) {
        xor ^= Long.numberOfTrailingZeros(n);
        n &= n - 1;
      }
      return xor == 0;
    });
  }
}
