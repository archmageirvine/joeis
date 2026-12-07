package irvine.oeis.a125;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A125658 Row sums of triangle A125653, in which column k equals the eigensequence of the matrix power A125653^k.
 * @author Gregory Morse
 */
public class A125658 extends RowSumSequence {

  /** Construct the sequence. */
  public A125658() {
    super(new A125653());
  }
}
