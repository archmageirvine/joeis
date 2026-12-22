package irvine.oeis.a316;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316296 a(n) = Sum_{k=1..n} f(k, n), where f(i, j) is the number of multiples of i greater than j and less than 2*j.
 * @author Gregory Morse
 */
public class A316296 extends LambdaSequence {

  /** Construct the sequence. */
  public A316296() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Integers.SINGLETON.sum(Z.valueOf(n).add(1).longValueExact(),
        Z.TWO.multiply(n).subtract(1).longValueExact(), i -> Z.ONE.subtract(new Q(i, k).ceiling())
        .add(new Q(i, k).floor()))));
  }
}
