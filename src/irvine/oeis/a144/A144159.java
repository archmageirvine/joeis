package irvine.oeis.a144;

import irvine.oeis.a006.A006054;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144159 Eigentriangle, sum of row n terms = A006054(n+2).
 * @author Gregory Morse
 */
public class A144159 extends Eigentriangle {

  /** Construct the sequence. */
  public A144159() {
    super(1, new A006054().skip(2), Input.SUMS);
  }
}
