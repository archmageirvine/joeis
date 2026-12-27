package irvine.oeis.a295;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A295368 For any number n &gt; 0 with s divisors, say d_1, d_2, ..., d_s such that d_1 = 1 &lt; d_2 &lt; ... &lt; d_s = n, the binary representation of a(n) is (d_1 mod 2, d_2 mod 2, ..., d_s mod 2).
 * @author Gregory Morse
 */
public class A295368 extends LambdaSequence {

  /** Construct the sequence. */
  public A295368() {
    super(1, n -> DivisorDigitFunctions.parityWord(n));
  }
}
