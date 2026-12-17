package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032114 "BIJ" (reversible, indistinct, labeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032114 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032114() {
    super(1, Type.BIJ, n -> Z.valueOf(n));
  }
}
