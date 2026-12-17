package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032062 "BGK" (reversible, element, unlabeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032062 extends A032061 {

  /** Construct the sequence. */
  public A032062() {
    super(k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
