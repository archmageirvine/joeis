package irvine.oeis.a108;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A108292 Row sums of triangle A108290.
 * @author Gregory Morse
 */
public class A108292 extends RowSumSequence {

  /** Construct the sequence. */
  public A108292() {
    super(0, new A108290());
  }
}
