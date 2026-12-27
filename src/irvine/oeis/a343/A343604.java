package irvine.oeis.a343;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A343604 a(n) is the least number &gt; n with the same sum of balanced ternary digits as n.
 * @author Gregory Morse
 */
public class A343604 extends LambdaSequence {

  /** Construct the sequence. */
  public A343604() {
    super(0, n -> TernaryWord.sameSumNeighbor(n, 1));
  }
}
