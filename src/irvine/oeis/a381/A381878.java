package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A381878 Prime numbers p such that the sum of the d_i-th prime numbers, where (d_i) are the nonzero digits of p, is also a prime.
 * @author Gregory Morse
 */
public class A381878 extends FilterSequence {

  /** Construct the sequence. */
  public A381878() {
    super(1, new A000040(), p -> {
      Z sum = Z.ZERO;
      for (final char c : p.toString().toCharArray()) {
        if (c != '0') {
          sum = sum.add(Functions.PRIME.z(c - '0'));
        }
      }
      return sum.isProbablePrime();
    });
  }
}
