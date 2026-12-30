package irvine.oeis.a278;

import irvine.oeis.LambdaSequence;

/**
 * A278504 Inverse permutation to A278503.
 * @author Gregory Morse
 */
public class A278504 extends LambdaSequence {

  /** Construct the sequence. */
  public A278504() {
    super(1, n -> {
      final long[] pos = A278528.position(n);
      return A278528.rank(pos[1], pos[0]);
    });
  }
}
