package irvine.oeis.a206;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206928 Position of n+cos(n) when {k+cos(k)} and {k+sin(k)} are jointly ranked; complement of A206929.
 * @author Gregory Morse
 */
public class A206928 extends LambdaSequence {

  /** Construct the sequence. */
  public A206928() {
    super(1, n -> {
      // Only the sine values at indices n-1, n and n+1 can change the rank.
      Z rank = Z.valueOf(n).add(Math.max(0, n - 2));
      final CR c = CR.valueOf(n).cos();
      for (int j = n == 1 ? 0 : -1; j <= 1; ++j) {
        if (CR.valueOf(n).add(CR.valueOf(j)).sin().add(CR.valueOf(j)).compareTo(c) < 0) {
          rank = rank.add(1);
        }
      }
      return rank;
    });
  }
}
