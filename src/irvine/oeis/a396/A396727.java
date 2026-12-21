package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A396727 a(n) is the numerator of the expected number of turns in the parallelized coupon anticollector's problem, also referred to as the generalized Yahtzee problem.
 * @author Gregory Morse
 */
public class A396727 extends LambdaSequence {

  /** Construct the sequence. */
  public A396727() {
    super(0, n ->
      Rationals.SINGLETON.sum(1, n, i -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i)))
        .multiply(new Q(Z.NEG_ONE.pow(i)).divide(new Q(Z.valueOf(n).subtract(1), n).pow(i)
        .subtract(1)))).num());
  }
}
