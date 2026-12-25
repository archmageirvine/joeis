package irvine.oeis.a371;

import irvine.oeis.base.BinaryIndexSubsets;

/**
 * A371289 Numbers whose binary indices have squarefree product.
 * @author Gregory Morse
 */
public class A371289 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A371289() {
    super(1, Type.SQUAREFREE_PRODUCT, true);
  }
}
