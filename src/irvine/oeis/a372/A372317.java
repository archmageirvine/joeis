package irvine.oeis.a372;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A372317 For any n &gt; 0 with leading ternary digit h = A122586(n), reverse digits in blocks in ternary expansion of n where blocks are separated by h's; a(0) = 0.
 * @author Gregory Morse
 */
public class A372317 extends LambdaSequence {

  /** Construct the sequence. */
  public A372317() {
    super(0, n -> TernaryDigitTransform.reverseBlocks(n, false, '0', true));
  }
}
