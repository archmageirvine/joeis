package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A000710 Number of partitions of n, with two kinds of 1, 2, 3 and 4.
 * @author Sean A. Irvine
 */
public class A000710 extends EulerTransform {

  /** Construct the sequence. */
  public A000710() {
    super(0, new LambdaSequence(1, k -> k <= 4 ? Z.TWO : Z.ONE), 1);
  }
}
