package irvine.oeis.a371;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A371635 For any number k &gt;= 0, let T_k be the triangle with values in {-1, 0, +1} whose base corresponds to the balanced ternary expansion of k (without leading zeros) and other values, say t above u and v, satisfy t+u+v = 0 mod 3; the balanced ternary expansion of a(n) corresponds to the left border of T_n (the most significant digit being at the bottom left corner).
 * @author Gregory Morse
 */
public class A371635 extends LambdaSequence {

  /** Construct the sequence. */
  public A371635() {
    super(0, n -> TernaryWord.edge(n, true));
  }
}
