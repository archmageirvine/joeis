package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032059 "BGK" (reversible, element, unlabeled) transform of 1,0,1,0,...
 * @author Sean A. Irvine
 */
public class A032059 extends A032058 {

  /** Construct the sequence. */
  public A032059() {
    super(k -> Z.valueOf(k & 1));
  }
}
