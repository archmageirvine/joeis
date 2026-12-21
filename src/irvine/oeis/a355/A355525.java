package irvine.oeis.a355;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A355525 Minimal difference between adjacent prime indices of n, or k if n is the k-th prime.
 * @author Gregory Morse
 */
public class A355525 extends LambdaSequence {

  /** Construct the sequence. */
  public A355525() {
    super(2, n -> {
      final int[] p = CompositionParts.primeIndices(Z.valueOf(n));
      return Z.valueOf(Arrays.stream(CompositionParts.differences(p, false)).min().orElse(p[0]));
    });
  }
}
