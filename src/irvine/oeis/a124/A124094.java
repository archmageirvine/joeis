package irvine.oeis.a124;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A124094 Table T(n,m) giving number of partitions of n such that all parts are coprime to m. Read along antidiagonals (increasing n, decreasing m).
 * @author Gregory Morse
 */
public class A124094 extends LambdaTriangle {

  /** Construct the sequence. */
  public A124094() {
    super(0, 0, 0, (n, k) -> {
      final Z[] counts = new Z[k + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int i = 1; i <= k; ++i) {
        if (Functions.GCD.i(i, n + 1 - k) == 1) {
          for (int j = i; j <= k; ++j) {
            counts[j] = counts[j].add(counts[j - i]);
          }
        }
      }
      return counts[k];
    });
  }
}
