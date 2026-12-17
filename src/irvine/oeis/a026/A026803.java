package irvine.oeis.a026;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A026803 Number of partitions of n in which the least part is 10.
 * @author Sean A. Irvine
 */
public class A026803 extends EulerTransform {

  /** Construct the sequence. */
  public A026803() {
    super(1, new LambdaSequence(1, k -> k < 10 ? Z.ZERO : Z.ONE), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1);
  }
}
