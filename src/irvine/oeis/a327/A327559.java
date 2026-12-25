package irvine.oeis.a327;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327559 Twice the median of {Stirling2(n, k), k = 0..n}.
 * @author Gregory Morse
 */
public class A327559 extends LambdaSequence {

  /** Construct the sequence. */
  public A327559() {
    super(1, n -> A327559.entry(Math.toIntExact(n)));
  }

  private static Z entry(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = Functions.STIRLING2.z(n, k);
    }
    Arrays.sort(row);
    return row[n / 2].add(row[(n + 1) / 2]);
  }
}
