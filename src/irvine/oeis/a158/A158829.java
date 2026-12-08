package irvine.oeis.a158;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A158829 Antidiagonal sums of square array A158825, in which row n lists the coefficients of the n-th iteration of x*C(x), where C(x) is the Catalan function (A000108).
 * x*C(x), where C(x) is the Catalan function (A000108).
 * @author Gregory Morse
 */
public class A158829 extends PrependSequence {

  /** Construct the sequence. */
  public A158829() {
    super(1, new RowSumSequence(new A158825()), 1);
  }
}
