package irvine.oeis.a348;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A348015 Number of periodic n X n matrices over GF(2).
 * @author Gregory Morse
 */
public class A348015 extends RowSumSequence {

  /** Construct the sequence. */
  public A348015() {
    super(new A348622());
  }
}
