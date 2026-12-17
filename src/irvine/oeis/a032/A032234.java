package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032234 "DGK" (bracelet, element, unlabeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032234 extends A032231 {

  /** Construct the sequence. */
  public A032234() {
    super(k -> Z.valueOf(2L * k - 1));
  }
}
