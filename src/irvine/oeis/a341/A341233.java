package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341233 Denominator of the expected fraction of guests without a napkin in Conway's napkin problem with n guests.
 * @author Gregory Morse
 */
public class A341233 extends LambdaSequence {

  /** Construct the sequence. */
  public A341233() {
    super(1, n ->
      Rationals.SINGLETON.sum(2, n, i -> new Q(Z.ONE.shiftLeft(i).subtract(4), Z.ONE.shiftLeft(i)
        .multiply(Functions.FACTORIAL.z(i)))).den());
  }
}
