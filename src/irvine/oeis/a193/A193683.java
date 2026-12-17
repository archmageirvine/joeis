package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A193683 Alternating row sums of Sheffer triangle A143495 (3-restricted Stirling2 numbers).
 * @author Georg Fischer
 */
public class A193683 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A193683() {
    super(new LambdaSequence(1, n -> n == 1 ? Z.TWO : Z.NEG_ONE));
  }
}
