package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242096 a(n) = (n mod 2) * pi( ceiling(n/2)-1 ), where pi is the prime counting function (A000720).
 * @author Gregory Morse
 */
public class A242096 extends LambdaSequence {

  /** Construct the sequence. */
  public A242096() {
    super(0, n ->
      Z.valueOf(n).mod(Z.TWO).multiply(Functions.PRIME_PI.z(new Q(n, 2).ceiling().subtract(1))));
  }
}
