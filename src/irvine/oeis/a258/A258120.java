package irvine.oeis.a258;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A258120 Number of Fibonacci numbers in the partition having Heinz number n.
 * @author Gregory Morse
 */
public class A258120 extends HeinzWords {

  /** Construct the sequence. */
  public A258120() {
    super(A258120::count);
  }

  private static boolean isFibonacci(final int n) {
    long a = 1;
    long b = 1;
    while (b < n) {
      final long c = a + b;
      a = b;
      b = c;
    }
    return b == n;
  }

  private static Z count(final int[] p) {
    return Z.valueOf(Arrays.stream(p).filter(A258120::isFibonacci).count());
  }
}
