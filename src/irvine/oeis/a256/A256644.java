package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256644 Numbers of alternating permutations where numbers at odd positions and even positions are monotone respectively.
 * @author Gregory Morse
 */
public class A256644 extends LambdaSequence {

  /** Construct the sequence. */
  public A256644() {
    super(0, n ->
      (Z.valueOf(n)
        .compareTo(Z.THREE) < 0) ? Z.ONE : (Z.valueOf(n).equals(Z.THREE) ? Z.TWO : Functions.CATALAN.z(new Q(n, 2).floor()).add(Functions.CATALAN.z(new Q(Z.valueOf(n).subtract(1), 2).floor())).add(2)));
  }
}
