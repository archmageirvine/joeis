package irvine.oeis.a401;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A401986 Row sums of the triangle A401985.
 * @author Gregory Morse
 */
public class A401986 extends RowSumSequence {

  /** Construct the sequence. */
  public A401986() {
    super(0, new A401985());
  }
}
