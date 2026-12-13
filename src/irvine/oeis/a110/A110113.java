package irvine.oeis.a110;

import irvine.oeis.a083.A083856;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A110113 Diagonal sums of A083856.
 * @author Gregory Morse
 */
public class A110113 extends RowSumSequence {

  /** Construct the sequence. */
  public A110113() {
    super(0, new A083856());
  }
}
