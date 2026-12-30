package irvine.oeis.a030;

import irvine.oeis.a038.A038023;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A030256 Number of nonisomorphic commutative groupoids with a nontrivial symmetry.
 * @author Gregory Morse
 */
public class A030256 extends RowSumSequence {

  /** Construct the sequence. */
  public A030256() {
    super(0, new A038023());
  }
}
