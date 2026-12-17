package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032024 "AGK" (ordered, elements, unlabeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032024 extends A032023 {

  /** Construct the sequence. */
  public A032024() {
    super(k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
