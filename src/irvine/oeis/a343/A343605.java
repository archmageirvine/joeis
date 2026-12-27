package irvine.oeis.a343;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A343605 a(n) is the greatest number &lt; n with the same sum of balanced ternary digits as n.
 * @author Gregory Morse
 */
public class A343605 extends LambdaSequence {

  /** Construct the sequence. */
  public A343605() {
    super(0, n -> TernaryWord.sameSumNeighbor(n, -1));
  }
}
