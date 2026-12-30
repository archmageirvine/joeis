package irvine.oeis.a003;

import irvine.oeis.PrependSequence;
import irvine.oeis.a347.A347700;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A003041 Number of vacuously transitive relations on n nodes up to isomorphism.
 * @author Gregory Morse
 */
public class A003041 extends PrependSequence {

  /** Construct the sequence. */
  public A003041() {
    super(0, new RowSumSequence(1, new A347700()), 1);
  }
}
