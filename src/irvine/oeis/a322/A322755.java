package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322755 Numerator of expected payoff in the "Guessing Card Colors" game with a 2n-card deck, using an optimal strategy.
 * @author Gregory Morse
 */
public class A322755 extends LambdaSequence {

  /** Construct the sequence. */
  public A322755() {
    super(1, n ->
      new Q(Z.valueOf(n)).subtract(new Q(1, 2)).add(new Q(Z.TWO.pow(Z.TWO.multiply(n).subtract(1)),
        Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n)))).num());
  }
}
