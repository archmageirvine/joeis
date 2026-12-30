package irvine.oeis.a030;

import irvine.oeis.a038.A038019;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A030255 Number of nonisomorphic commutative groupoids with no symmetry.
 * @author Gregory Morse
 */
public class A030255 extends RowSumSequence {

  /** Construct the sequence. */
  public A030255() {
    super(0, new A038019(true, false));
  }
}
