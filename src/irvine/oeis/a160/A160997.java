package irvine.oeis.a160;

import irvine.oeis.a035.A035513;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A160997 Antidiagonal sums of the Wythoff array A035513.
 * @author Gregory Morse
 */
public class A160997 extends RowSumSequence {

  /** Construct the sequence. */
  public A160997() {
    super(1, new A035513());
  }
}
