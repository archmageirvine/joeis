package irvine.oeis.a278;

import irvine.oeis.LambdaSequence;

/**
 * A278506 Inverse permutation to A278505.
 * @author Gregory Morse
 */
public class A278506 extends LambdaSequence {

  /** Construct the sequence. */
  public A278506() {
    super(1, n -> {
      final long[] pos = A278528.position(n);
      return A278528.rank(pos[0], pos[1]);
    });
  }
}
