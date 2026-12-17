package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032233 "DGK" (bracelet, element, unlabeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032233 extends A032231 {

  /** Construct the sequence. */
  public A032233() {
    super(Z::valueOf);
  }
}
