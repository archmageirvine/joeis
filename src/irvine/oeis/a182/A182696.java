package irvine.oeis.a182;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A182696 a(n) = the largest 4-digit number with exactly n divisors, a(n) = 0 if no such number exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A182696 extends FiniteSequence {

  private static int[] largest() {
    final int[] values = new int[10000];
    int max = 0;
    for (int k = 1000; k < 10000; ++k) {
      final int d = Functions.SIGMA0.i(k);
      values[d - 1] = k;
      max = Math.max(max, d);
    }
    return Arrays.copyOf(values, max);
  }

  /** Construct the sequence. */
  public A182696() {
    super(1, FINITE, largest());
  }
}
