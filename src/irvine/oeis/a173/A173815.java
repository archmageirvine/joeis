package irvine.oeis.a173;

import irvine.oeis.a036.A036261;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A173815 Sum of the numbers in the n-th row of Gilbreath's triangle (A036261).
 * @author Gregory Morse
 */
public class A173815 extends RowSumSequence {

  /** Construct the sequence. */
  public A173815() {
    super(1, new A036261());
  }
}
