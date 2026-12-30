package irvine.oeis.a265;

import irvine.oeis.LambdaSequence;

/**
 * A265348 Inverse permutation to A265347.
 * @author Gregory Morse
 */
public class A265348 extends LambdaSequence {

  /** Construct the sequence. */
  public A265348() {
    super(1, n -> A265346.rank(A265910.reverse(n), true));
  }
}
