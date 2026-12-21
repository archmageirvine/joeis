package irvine.oeis.a144;

import irvine.oeis.a006.A006318;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144156 Eigentriangle, row sums = A006318.
 * @author Gregory Morse
 */
public class A144156 extends Eigentriangle {

  /** Construct the sequence. */
  public A144156() {
    super(0, new A006318(), Input.SUMS);
  }
}
