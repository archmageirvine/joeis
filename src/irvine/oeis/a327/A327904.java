package irvine.oeis.a327;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327904 Number of labeled simple graphs with vertices {1..n} such that every edge has a different sum.
 * @author Gregory Morse
 */
public class A327904 extends LambdaSequence {

  /** Construct the sequence. */
  public A327904() {
    super(0, n ->
      Integers.SINGLETON.product(1, Z.TWO.multiply(n).add(1).longValueExact(), k -> new Q(k,
        4).ceiling()));
  }
}
