package irvine.oeis.a362;

import irvine.math.predicate.Predicates;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362989 a(n) = lcm({i + 1, i = 0..n}) / Product_{d | n, d + 1 prime} d.
 * @author Gregory Morse
 */
public class A362989 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362989() {
    super(0, new A003418().skip(1), (n, v) -> n == 0 ? Z.ONE
      : v.divide(Integers.SINGLETON.productdiv(n, d -> Predicates.PRIME.is(d + 1) ? Z.valueOf(d + 1) : Z.ONE)));
  }
}
