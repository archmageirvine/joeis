package irvine.oeis.a225;

import irvine.math.partition.FrequencyProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225486 Maximal frequency depth for the partitions of n.
 * @author Gregory Morse
 */
public class A225486 extends LambdaSequence {
  /** Construct the sequence. */
  public A225486() {
    super(1, n -> n == 1 ? Z.ZERO : Z.valueOf(FrequencyProfiles.maximum(Math.toIntExact(n))));
  }
}
