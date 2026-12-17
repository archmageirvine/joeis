package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032025 "AGK" (ordered, elements, unlabeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032025 extends A032023 {

  /** Construct the sequence. */
  public A032025() {
    super(Z::valueOf);
  }
}
