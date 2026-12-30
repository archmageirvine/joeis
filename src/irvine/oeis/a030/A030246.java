package irvine.oeis.a030;

import irvine.oeis.a038.A038020;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A030246 Number of nonisomorphic groupoids with a nontrivial symmetry.
 * @author Gregory Morse
 */
public class A030246 extends RowSumSequence {

  /** Construct the sequence. */
  public A030246() {
    super(0, new A038020());
  }
}
