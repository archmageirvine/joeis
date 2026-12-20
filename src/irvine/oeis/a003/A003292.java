package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A003292 Number of 4-line partitions of n decreasing across rows.
 * @author Sean A. Irvine
 */
public class A003292 extends EulerTransform {

  /** Construct the sequence. */
  public A003292() {
    super(1, new LambdaSequence(1, k -> Z.valueOf(k > 2 ? 2 : 1)));
  }
}
