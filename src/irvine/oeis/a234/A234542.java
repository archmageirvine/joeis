package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A234542 Positive integer solutions to sigma(sigma(k) - k - 3)/phi(k - phi(k) + 3) = 3.
 * @author Gregory Morse
 */
public class A234542 extends FilterSequence {

  /** Construct the sequence. */
  public A234542() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(1, Functions.SIGMA.z(1, n).subtract(n).subtract(3)), Functions.PHI.z(n
        .subtract(Functions.PHI.z(n)).add(3))).equals(new Q(Z.valueOf(3))));
  }
}
