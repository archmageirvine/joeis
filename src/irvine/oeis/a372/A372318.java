package irvine.oeis.a372;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A372318 For any n &gt; 0, reverse digits in blocks in balanced ternary expansion of n where blocks are separated by 1's; a(0) = 0.
 * @author Gregory Morse
 */
public class A372318 extends LambdaSequence {

  /** Construct the sequence. */
  public A372318() {
    super(0, n -> TernaryDigitTransform.reverseBlocks(n, true, '1', false));
  }
}
