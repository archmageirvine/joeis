package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A193684 Alternating row sums of Sheffer triangle A143496 (4-restricted Stirling2 numbers).
 * @author Georg Fischer
 */
public class A193684 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A193684() {
    super(new LambdaSequence(1, n -> n == 1 ? Z.THREE : Z.NEG_ONE));
  }
}
