package irvine.oeis.a144;

import irvine.oeis.a005.A005408;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144106 Eigentriangle, row sums = (2n + 1).
 * @author Gregory Morse
 */
public class A144106 extends Eigentriangle {

  /** Construct the sequence. */
  public A144106() {
    super(0, new A005408(), Input.SUMS);
  }
}
