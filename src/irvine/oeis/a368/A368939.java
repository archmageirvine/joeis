package irvine.oeis.a368;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A368939 Numbers k such that the sum of the digits times the sum of the fourth powers of the digits equals k.
 * @author Georg Fischer
 */
public class A368939 extends FiniteSequence {

  /** Construct the sequence. */
  public A368939() {
    // For d digits, n <= 59049d^2, so d <= 7.
    super(1, FINITE, IntStream.rangeClosed(0, 59049 * 49).filter(n -> {
      int sum = 0;
      int fourth = 0;
      for (int k = n; k != 0; k /= 10) {
        final int d = k % 10;
        sum += d;
        fourth += d * d * d * d;
      }
      return sum * fourth == n;
    }).toArray());
  }
}
