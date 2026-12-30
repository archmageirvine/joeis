package irvine.oeis.a112;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A112706 Row sums of triangle A112705.
 * @author Gregory Morse
 */
public class A112706 extends RowSumSequence {

  /** Construct the sequence. */
  public A112706() {
    super(0, new A112705());
  }
}
