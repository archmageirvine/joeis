package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A001452 Number of 5-line partitions of n.
 * @author Sean A. Irvine
 */
public class A001452 extends EulerTransform {

  /** Construct the sequence. */
  public A001452() {
    super(0, new LambdaSequence(1, k -> Z.valueOf(Math.min(k, 5))), 1);
  }
}
