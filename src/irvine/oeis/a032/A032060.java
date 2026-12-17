package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032060 "BGK" (reversible, element, unlabeled) transform of 0,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032060 extends A032058 {

  /** Construct the sequence. */
  public A032060() {
    super(k -> k == 1 ? Z.ZERO : Z.ONE);
  }
}
