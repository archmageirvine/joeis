package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A000991 Number of 3-line partitions of n.
 * @author Sean A. Irvine
 */
public class A000991 extends EulerTransform {

  /** Construct the sequence. */
  public A000991() {
    super(0, new LambdaSequence(1, k -> Z.valueOf(Math.min(k, 3))), 1);
  }
}
