package irvine.oeis.a163;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A163365 Row sums of A163357 and A163359.
 * @author Gregory Morse
 */
public class A163365 extends RowSumSequence {

  /** Construct the sequence. */
  public A163365() {
    super(new A163357());
  }
}
