package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032232 "DGK" (bracelet, element, unlabeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032232 extends A032231 {

  /** Construct the sequence. */
  public A032232() {
    super(k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
