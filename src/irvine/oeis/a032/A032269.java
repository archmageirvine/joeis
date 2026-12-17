package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032269 "DIJ" (bracelet, indistinct, labeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032269 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032269() {
    super(0, Type.DIJ, n -> Z.valueOf(n));
  }
}
