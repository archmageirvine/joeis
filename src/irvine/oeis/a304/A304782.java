package irvine.oeis.a304;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304782 a(n) = [x^n] (1/(1 - x))*Product_{k&gt;=1} (1 + n*x^k).
 * @author Gregory Morse
 */
public class A304782 extends LambdaSequence {

  /** Construct the sequence. */
  public A304782() {
    super(0, index -> {
      final int n = Math.toIntExact(index);
      final Z[] counts = new Z[n + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int k = 1; k <= n; ++k) {
        for (int j = n; j >= k; --j) {
          counts[j] = counts[j].add(counts[j - k].multiply(n));
        }
      }
      return Arrays.stream(counts).reduce(Z.ZERO, Z::add);
    });
  }
}
