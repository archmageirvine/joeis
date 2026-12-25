package irvine.oeis.a325;

import irvine.math.partition.FrequencyProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325759 Number of distinct frequencies in the frequency span of n.
 * @author Gregory Morse
 */
public class A325759 extends LambdaSequence {
  /** Construct the sequence. */
  public A325759() {
    super(1, n -> Z.valueOf(FrequencyProfiles.signature(Z.valueOf(n)).length));
  }
}
