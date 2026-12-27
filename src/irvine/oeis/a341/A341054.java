package irvine.oeis.a341;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A341054 For any number n with balanced ternary expansion (d_1, ..., d_k), the balanced ternary expansion of a(n), say (t_1, ..., t_k), satisfies t_m = d_1 + ... + d_m mod 3 for m = 1..k.
 * @author Gregory Morse
 */
public class A341054 extends LambdaSequence {

  /** Construct the sequence. */
  public A341054() {
    super(0, n -> TernaryWord.prefixSum(n, false));
  }
}
