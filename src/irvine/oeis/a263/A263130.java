package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.MixedRadixDigitProduct;

/**
 * A263130 Least number such that the product of its digits in factorial base is n.
 * @author Gregory Morse
 */
public class A263130 extends LambdaSequence {

  /** Construct the sequence. */
  public A263130() {
    super(1, n -> MixedRadixDigitProduct.least(n, k -> k + 2));
  }
}
