package irvine.oeis.a368;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.TernaryMaskRows;

/**
 * A368240 Inverse permutation to A368239.
 * @author Gregory Morse
 */
public class A368240 extends LambdaSequence {

  /** Construct the sequence. */
  public A368240() {
    super(0, n -> TernaryMaskRows.index(n, TernaryMaskRows.BALANCED_ONES));
  }
}
