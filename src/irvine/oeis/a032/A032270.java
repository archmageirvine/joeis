package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032270 "DIJ" (bracelet, indistinct, labeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032270 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032270() {
    super(0, Type.DIJ, n -> Z.valueOf(2L * n - 1));
  }
}
