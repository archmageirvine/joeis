package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A091009 Number of triples (u,v,w) of divisors of n with v-u = w-v, and u &lt; v &lt; w.
 * @author Gregory Morse
 */
public class A091009 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A091009() {
    super(1, 1, true, (n, x, y) -> x.isEven() == y.isEven() && n.multiply2().mod(x.add(y)).isZero() ? Z.ONE : Z.ZERO);
  }
}
