package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032267 "DIJ" (bracelet, indistinct, labeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032267 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032267() {
    super(0, Type.DIJ, n -> n == 1 ? Z.TWO : Z.ONE);
  }
}
