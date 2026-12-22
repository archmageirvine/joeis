package irvine.oeis.a132;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A132876 Row sums of triangle A132875.
 * @author Gregory Morse
 */
public class A132876 extends RowSumSequence {

  /** Construct the sequence. */
  public A132876() {
    super(0, new A132875());
  }
}
