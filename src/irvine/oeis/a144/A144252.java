package irvine.oeis.a144;

import irvine.oeis.a054.A054142;
import irvine.oeis.triangle.ColumnScaledEigentriangle;

/**
 * A144252 Eigentriangle, row sums = A144251 shifted, right border = A144251.
 * @author Gregory Morse
 */
public class A144252 extends ColumnScaledEigentriangle {

  /** Construct the sequence. */
  public A144252() {
    super(0, new A054142());
  }
}
