package irvine.oeis.a185;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A185187 Smallest number for which the greedy algorithm fails to find the sum of n-th powers with at most A002804 terms.
 * @author Gregory Morse
 */
public class A185187 extends LambdaSequence {

  /** Construct the sequence. */
  public A185187() {
    super(2, n ->
      Z.valueOf(n).equals(Z.TWO) ? Z.valueOf(23) : Z.THREE.pow(n).add(new Q(Z.THREE.pow(n),
        Z.ONE.shiftLeft(n)).floor().subtract(1).multiply(Z.ONE.shiftLeft(n))).add(Z.ONE.shiftLeft(n)
        .subtract(1)));
  }
}
