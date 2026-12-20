package irvine.oeis.a382;

import java.util.function.Consumer;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A382510 a(n) is the number of solutions to the "sum equals product" riddle with n prices v_j, i.e., find positive integers v_j, v_{j+1}&gt;=v_j such that 100^(n-1)*Sum_{k=1..n} v_k = Product_{k=1..n} v_k.
 * @author Georg Fischer
 */
public class A382510 extends LambdaSequence {

  /** Construct the sequence. */
  public A382510() {
    super(1, n -> Z.valueOf(solutions(Math.toIntExact(n), prices -> { })));
  }

  /**
   * Visit the nondecreasing solutions in cents.
   * @param n number of prices
   * @param consumer receives each solution
   * @return number of solutions
   */
  public static long solutions(final int n, final Consumer<long[]> consumer) {
    if (n == 1) {
      // The one-price convention in the example.
      consumer.accept(new long[] {100});
      return 1;
    }
    return search(new long[n], 0, 0, 1, Z.valueOf(100).pow(n - 1).longValueExact(), consumer);
  }

  private static long search(final long[] prices, final int pos, final long sum, final long product, final long scale, final Consumer<long[]> consumer) {
    final int left = prices.length - pos;
    final long lo = pos == 0 ? 1 : prices[pos - 1];
    long count = 0;
    if (left == 2) {
      // The final price y = scale*(sum+x)/(product*x-scale) decreases with x.
      for (long x = Math.max(lo, scale / product + 1); ; ++x) {
        final long den = Math.multiplyExact(product, x) - scale;
        final long num = Math.multiplyExact(scale, Math.addExact(sum, x));
        if (num / den < x) {
          return count;
        }
        if (num % den == 0) {
          prices[pos] = x;
          prices[pos + 1] = num / den;
          consumer.accept(prices.clone());
          ++count;
        }
      }
    }
    // Product/sum increases in each price. Set all remaining prices to x for a lower bound.
    for (long x = lo; ; ++x) {
      long min = product;
      for (int j = 0; j < left; ++j) {
        min = Math.multiplyExact(min, x);
      }
      if (min > Math.multiplyExact(scale, Math.addExact(sum, Math.multiplyExact(left, x)))) {
        return count;
      }
      prices[pos] = x;
      count = Math.addExact(count, search(prices, pos + 1, sum + x, product * x, scale, consumer));
    }
  }
}
