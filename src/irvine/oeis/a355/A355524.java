package irvine.oeis.a355;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A355524 Minimal difference between adjacent prime indices of n &gt; 1, or 0 if n is prime.
 * @author Gregory Morse
 */
public class A355524 extends LambdaSequence {

  /** Construct the sequence. */
  public A355524() {
    super(2, n -> {
      final int[] p = CompositionParts.primeIndices(Z.valueOf(n));
      return Z.valueOf(Arrays.stream(CompositionParts.differences(p, false)).min().orElse(0));
    });
  }
}
