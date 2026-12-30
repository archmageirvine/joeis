package irvine.oeis.a030;

import irvine.oeis.a038.A038019;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A030245 Number of nonisomorphic groupoids with no symmetry.
 * @author Gregory Morse
 */
public class A030245 extends RowSumSequence {

  /** Construct the sequence. */
  public A030245() {
    super(0, new A038019());
  }
}
