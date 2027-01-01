package irvine.oeis.a160;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A160466 Row sums of the Eta triangle A160464.
 * @author Gregory Morse
 */
public class A160466 extends RowSumSequence {

  /** Construct the sequence. */
  public A160466() {
    super(2, new A160464());
  }
}
