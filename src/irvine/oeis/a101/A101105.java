package irvine.oeis.a101;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A101105 Row sums of triangle A101224, which is related to the Flavius sieve (A000960).
 * @author Gregory Morse
 */
public class A101105 extends RowSumSequence {

  /** Construct the sequence. */
  public A101105() {
    super(1, new A101224());
  }
}
