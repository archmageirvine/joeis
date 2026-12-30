package irvine.oeis.a336;

import java.util.Arrays;
import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336421 Number of ways to choose a divisor of a divisor, both having distinct prime exponents, of the n-th superprimorial number A006939(n).
 * @author Gregory Morse
 */
public class A336421 extends LambdaSequence {

  /** Construct the sequence. */
  public A336421() {
    super(0, n -> count(IntStream.rangeClosed(1, n.intValue()).toArray()));
  }

  // Process positive exponents in decreasing order, first on the outer
  // divisor and then on the inner one. Each can be assigned at most once.
  static Z count(final int[] bounds) {
    final Z[][] ways = new Z[bounds.length + 1][bounds.length + 1];
    for (final Z[] row : ways) {
      Arrays.fill(row, Z.ZERO);
    }
    ways[0][0] = Z.ONE;
    int eligible = 0;
    for (int e = bounds.length == 0 ? 0 : bounds[bounds.length - 1]; e > 0; --e) {
      while (eligible < bounds.length && bounds[bounds.length - eligible - 1] >= e) {
        ++eligible;
      }
      for (int j = eligible; j > 0; --j) {
        for (int k = 0; k < j; ++k) {
          ways[j][k] = ways[j][k].add(ways[j - 1][k].multiply(eligible - j + 1));
        }
        // Only primes already selected for the outer divisor are eligible.
        for (int k = j; k > 0; --k) {
          ways[j][k] = ways[j][k].add(ways[j][k - 1].multiply(j - k + 1));
        }
      }
    }
    return Arrays.stream(ways).flatMap(Arrays::stream).reduce(Z.ZERO, Z::add);
  }
}
