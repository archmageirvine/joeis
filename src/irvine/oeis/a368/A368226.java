package irvine.oeis.a368;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.TernaryMaskRows;

/**
 * A368226 Inverse permutation to A368225.
 * @author Gregory Morse
 */
public class A368226 extends LambdaSequence {

  /** Construct the sequence. */
  public A368226() {
    super(0, n -> TernaryMaskRows.index(n, TernaryMaskRows.BALANCED_SUPPORT));
  }
}
