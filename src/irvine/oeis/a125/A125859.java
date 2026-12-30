package irvine.oeis.a125;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A125859 Antidiagonal sums of table A125860.
 * @author Gregory Morse
 */
public class A125859 extends RowSumSequence {

  /** Construct the sequence. */
  public A125859() {
    super(0, new A125860());
  }
}
