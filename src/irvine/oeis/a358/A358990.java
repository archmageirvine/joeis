package irvine.oeis.a358;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358990 a(n) is the product of the first n odd numbers not divisible by 5.
 * @author Gregory Morse
 */
public class A358990 extends LambdaSequence {

  /** Construct the sequence. */
  public A358990() {
    super(0, n ->
      Integers.SINGLETON.product(1, n, k -> Z.TWO.multiply(k).add(new Q(Z.valueOf(k).subtract(3),
        4).floor().multiply(2)).add(1)));
  }
}
