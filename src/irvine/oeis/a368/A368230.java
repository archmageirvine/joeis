package irvine.oeis.a368;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.TernaryMaskRows;

/**
 * A368230 Inverse permutation to A368229.
 * @author Gregory Morse
 */
public class A368230 extends LambdaSequence {

  /** Construct the sequence. */
  public A368230() {
    super(0, n -> TernaryMaskRows.index(n, TernaryMaskRows.SUPPORT));
  }
}
