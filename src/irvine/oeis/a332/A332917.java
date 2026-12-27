package irvine.oeis.a332;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A332917 A332916(n)/2^a(n) is the average number of binary strings of length n with Levenshtein distance &lt;= 3 from a uniform randomly sampled binary string of this length.
 * @author Gregory Morse
 */
public class A332917 extends LambdaSequence {

  /** Construct the sequence. */
  public A332917() {
    super(3, n ->
      Z.valueOf(new Q(Z.SIX.multiply(n).add(40).subtract(Z.valueOf(n).square().multiply(4)),
        Z.ONE.shiftLeft(n)).subtract(new Q(83, 2)).add(new Q(Z.valueOf(331).multiply(n), 12))
        .subtract(Z.valueOf(n).square().multiply(6)).add(new Q(Z.valueOf(n).pow(3).multiply(2),
        3)).den().bitLength()).subtract(1));
  }
}
