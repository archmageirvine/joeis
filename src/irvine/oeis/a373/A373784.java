package irvine.oeis.a373;

import irvine.oeis.a053.A053290;
import irvine.oeis.a348.A348622;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A373784 Number of n X n periodic matrices over GF(3).
 * @author Gregory Morse
 */
public class A373784 extends RowSumSequence {

  /** Construct the sequence. */
  public A373784() {
    super(new A348622(new A053290()));
  }
}
