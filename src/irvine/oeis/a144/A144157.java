package irvine.oeis.a144;

import irvine.oeis.a011.A011782;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144157 Eigentriangle, row sums = A011782: (1, 1, 2, 4, 8, 16, ...).
 * @author Gregory Morse
 */
public class A144157 extends Eigentriangle {

  /** Construct the sequence. */
  public A144157() {
    super(0, new A011782(), Input.SUMS);
  }
}
