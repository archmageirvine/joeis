package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A385213 Number of maximal runs of consecutive parts increasing by 1 in the prime indices of n (with multiplicity).
 * @author Gregory Morse
 */
public class A385213 extends LambdaSequence {

  /** Construct the sequence. */
  public A385213() {
    super(1, n -> {
      final int[] p = CompositionParts.primeIndices(Z.valueOf(n));
      long runs = p.length == 0 ? 0 : 1;
      for (int j = 1; j < p.length; ++j) {
        if (p[j] != p[j - 1] + 1) {
          ++runs;
        }
      }
      return Z.valueOf(runs);
    });
  }
}
