package irvine.oeis.a361;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A361832 For any number k &gt;= 0, let T_k be the triangle whose base corresponds to the ternary expansion of k (without leading zeros) and other values, say t above u and v, satisfy t = (-u-v) mod 3; the ternary expansion of a(n) corresponds to the left border of T_n (the most significant digit being at the bottom left corner).
 * @author Gregory Morse
 */
public class A361832 extends LambdaSequence {

  /** Construct the sequence. */
  public A361832() {
    super(0, n -> TernaryWord.edge(n, false));
  }
}
