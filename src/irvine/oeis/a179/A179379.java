package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a074.A074664;
import java.util.Arrays;
import java.util.function.Function;

/**
 * A179379 Row sums of the triangle A179380 related to Bell numbers.
 * @author Gregory Morse
 */
public class A179379 extends LambdaSequence {

  private static Function<Long, Z> rowSums() {
    final DirectSequence weights = DirectSequence.create(new A074664());
    return n -> {
      final int limit = Math.toIntExact(n);
      final Z[] counts = new Z[limit + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int k = 1; k <= limit; ++k) {
        final Z w = weights.a(k);
        for (int j = k; j <= limit; ++j) {
          counts[j] = counts[j].add(counts[j - k].multiply(w));
        }
      }
      return counts[limit];
    };
  }

  /** Construct the sequence. */
  public A179379() {
    super(0, rowSums());
  }
}
