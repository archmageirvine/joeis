package irvine.oeis.a126;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A126469 Row sums of triangle A126465.
 * @author Gregory Morse
 */
public class A126469 extends RowSumSequence {

  /** Construct the sequence. */
  public A126469() {
    super(new A126465());
  }
}
