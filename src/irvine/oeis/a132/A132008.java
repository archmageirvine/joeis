package irvine.oeis.a132;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A132008 Row sums of triangle A132007.
 * @author Gregory Morse
 */
public class A132008 extends RowSumSequence {

  /** Construct the sequence. */
  public A132008() {
    super(0, new A132007());
  }
}
