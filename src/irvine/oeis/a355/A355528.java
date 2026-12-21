package irvine.oeis.a355;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A355528 Minimal difference between adjacent 0-prepended prime indices of n &gt; 1.
 * @author Gregory Morse
 */
public class A355528 extends LambdaSequence {

  /** Construct the sequence. */
  public A355528() {
    super(2, n -> {
      final int[] p = CompositionParts.primeIndices(Z.valueOf(n));
      return Z.valueOf(Arrays.stream(CompositionParts.differences(p, true)).min().orElse(p[0]));
    });
  }
}
