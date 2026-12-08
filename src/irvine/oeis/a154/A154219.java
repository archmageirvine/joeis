package irvine.oeis.a154;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A154219 Row sums of modified Fibonomial triangle A154218.
 * @author Gregory Morse
 */
public class A154219 extends RowSumSequence {

  /** Construct the sequence. */
  public A154219() {
    super(new A154218());
  }
}
