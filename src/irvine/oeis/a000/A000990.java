package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A000990 Number of plane partitions of n with at most two rows.
 * @author Sean A. Irvine
 */
public class A000990 extends EulerTransform {

  /** Construct the sequence. */
  public A000990() {
    super(0, new LambdaSequence(1, k -> Z.valueOf(Math.min(k, 2))), 1);
  }
}
