package irvine.oeis.a371;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A371276 Nonnegative numbers whose balanced ternary expansions have no consecutive equal digits (with offset 0).
 * @author Gregory Morse
 */
public class A371276 extends LambdaSequence {

  /** Construct the sequence. */
  public A371276() {
    super(0, n -> TernaryWord.distinctNeighbors(n));
  }
}
