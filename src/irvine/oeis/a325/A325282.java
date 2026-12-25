package irvine.oeis.a325;

import irvine.math.partition.FrequencyProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325282 Maximum adjusted frequency depth among integer partitions of n.
 * @author Gregory Morse
 */
public class A325282 extends LambdaSequence {
  /** Construct the sequence. */
  public A325282() {
    super(0, n -> Z.valueOf(FrequencyProfiles.maximum(Math.toIntExact(n))));
  }
}
