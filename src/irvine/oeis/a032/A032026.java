package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032026 "AGK" (ordered, elements, unlabeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032026 extends A032023 {

  /** Construct the sequence. */
  public A032026() {
    super(k -> Z.valueOf(2L * k - 1));
  }
}
