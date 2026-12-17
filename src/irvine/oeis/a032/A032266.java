package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032266 "DIJ" (bracelet, indistinct, labeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032266 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032266() {
    super(0, Type.DIJ, n -> Z.TWO);
  }
}
