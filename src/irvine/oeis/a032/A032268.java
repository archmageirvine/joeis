package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032268 "DIJ" (bracelet, indistinct, labeled) transform of 3,3,3,3,...
 * @author Sean A. Irvine
 */
public class A032268 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032268() {
    super(0, Type.DIJ, n -> Z.THREE);
  }
}
