package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A098507 Diagonal sums of the number triangle A098505.
 * @author Gregory Morse
 */
public class A098507 extends LambdaSequence {

  /** Construct the sequence. */
  public A098507() {
    super(0, n ->
      Integers.SINGLETON.sum(0, new Q(n, 2).floor().longValueExact(), k -> new Q(Z.valueOf(n).subtract(k)
        .add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(k))),
        Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(Z.TWO.multiply(k)), Z.valueOf(n)
        .subtract(k))).num()));
  }
}
