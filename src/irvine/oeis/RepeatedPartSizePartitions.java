package irvine.oeis;

import java.util.function.LongPredicate;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * Partitions over a set of part sizes in which every size used occurs at least twice.
 * @author Gregory Morse
 */
public class RepeatedPartSizePartitions extends EulerTransform {
  /**
   * Construct the sequence.
   * @param allowed allowed part sizes
   */
  public RepeatedPartSizePartitions(final LongPredicate allowed) {
    // For size k, the factor is (1+x^(3k))/(1-x^(2k)).
    super(0, new LambdaSequence(1, n -> Z.valueOf((n % 2 == 0 && allowed.test(n / 2) ? 1 : 0)
      + (n % 3 == 0 && allowed.test(n / 3) ? 1 : 0)
      - (n % 6 == 0 && allowed.test(n / 6) ? 1 : 0))), 1);
  }
}
