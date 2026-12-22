package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A209257 A musically inspired Titius-Bode-like sequence based on the geometric division of 4- and 5-dimensional space: Z_(n+1) = 3 * (C(n-1, 0) + C(n-1, 1) + C(n-1, 2) + C(n-1, 3) + C(n-1, 4) + C(n-1, 5)*A059620(n+6)) + 4.
 * @author Gregory Morse
 */
public class A209257 extends LambdaSequence {

  /** Construct the sequence. */
  public A209257() {
    super(0, n ->
      Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.ZERO).add(Functions.BINOMIAL.z(Z.valueOf(n)
        .subtract(1), Z.ONE)).add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.TWO))
        .add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.THREE))
        .add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.FOUR))
        .add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.FIVE).multiply(new Q(Z.valueOf(n).add(6)
        .multiply(5).add(7), 12).floor().subtract(new Q(Z.valueOf(n).add(6).multiply(5).add(2),
        12).floor()))).multiply(3).add(4));
  }
}
