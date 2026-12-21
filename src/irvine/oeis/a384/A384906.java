package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A384906 Number of maximal anti-runs of consecutive parts not increasing by 1 in the prime indices of n (with multiplicity).
 * @author Gregory Morse
 */
public class A384906 extends LambdaSequence {

  /** Construct the sequence. */
  public A384906() {
    super(1, n -> {
      final int[] p = CompositionParts.primeIndices(Z.valueOf(n));
      long runs = p.length == 0 ? 0 : 1;
      for (int j = 1; j < p.length; ++j) {
        if (p[j] == p[j - 1] + 1) {
          ++runs;
        }
      }
      return Z.valueOf(runs);
    });
  }
}
