package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a378.A378175;

/**
 * A318871 Minimum Heinz number of a factorization of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A318871 extends LambdaSequence {

  /** Construct the sequence. */
  public A318871() {
    super(1, n -> A378175.row(n, false).get(0));
  }
}
