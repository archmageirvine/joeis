package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032182 "CIJ" (necklace, indistinct, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032182 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032182() {
    super(1, Type.CIJ, n -> n == 1 ? Z.TWO : Z.ONE);
  }
}
