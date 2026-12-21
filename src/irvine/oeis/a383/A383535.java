package irvine.oeis.a383;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A383535 Heinz number of the positive first differences of the 0-prepended prime indices of n.
 * @author Gregory Morse
 */
public class A383535 extends LambdaSequence {

  /** Construct the sequence. */
  public A383535() {
    super(1, n -> CompositionParts.heinz(Arrays.stream(CompositionParts.differences(CompositionParts.primeIndices(Z.valueOf(n)), true)).filter(k -> k > 0).toArray()));
  }
}
