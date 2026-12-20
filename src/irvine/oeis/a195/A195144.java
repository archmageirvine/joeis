package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A195144 Reversal of n equals the sum of the reversals of the anti-divisors of n.
 * @author Georg Fischer
 */
public class A195144 extends LambdaSequence {

  /** Construct the sequence. */
  public A195144() {
    super(1, n -> {
      long count = 0;
      long start = 1;
      while (true) {
        final long[] sums = new long[(int) Math.min(start, 1 << 19)];
        final long end = Math.addExact(start, sums.length);
        for (long d = 2; d + d / 2 < end; ++d) {
          final long rev = Functions.REVERSE.l(d);
          // The nearest residues to half of d are precisely the antidivisor cases.
          for (long r = d / 2; r <= (d + 1) / 2; ++r) {
            final long first = Math.max(1, (start - r + d - 1) / d);
            for (long k = first * d + r; k < end; k += d) {
              final int j = (int) (k - start);
              sums[j] = Math.addExact(sums[j], rev);
            }
          }
        }
        for (int j = 0; j < sums.length; ++j) {
          if (Functions.REVERSE.l(start + j) == sums[j] && ++count == n) {
            return Z.valueOf(start + j);
          }
        }
        start = end;
      }
    });
  }
}
