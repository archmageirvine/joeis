package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A263132 Positive values of m such that binomial(4*m - 1, m) is odd.
 * @author Gregory Morse
 */
public class A263132 extends LambdaSequence {

  private static Z term(final long n) {
    final Z[] sr = Z.valueOf(n).multiply(4).subtract(3).sqrtAndRemainder();
    final int t = sr[1].add(1).divide2().intValueExact();
    return Z.ONE.shiftLeft(sr[0].intValueExact()).add(Z.ONE.shiftLeft(t)).divide(3);
  }

  /** Construct the sequence. */
  public A263132() {
    super(1, A263132::term);
  }
}
