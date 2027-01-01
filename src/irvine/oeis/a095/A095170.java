package irvine.oeis.a095;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A095170 Row sums of A095167.
 * @author Gregory Morse
 */
public class A095170 extends RowSumSequence {

  /** Construct the sequence. */
  public A095170() {
    super(1, new A095167());
  }
}
