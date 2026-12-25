package irvine.oeis.a225;

import irvine.math.partition.FrequencyProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225491 Maximal frequency depth for multisets over an alphabet of n letters.
 * @author Gregory Morse
 */
public class A225491 extends LambdaSequence {
  /** Construct the sequence. */
  public A225491() {
    super(1, n -> n == 1 ? Z.ZERO : Z.valueOf(2L + FrequencyProfiles.maximum(Math.toIntExact(n))));
  }
}
