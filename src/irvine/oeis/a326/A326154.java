package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a003.A003963;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A326154 Denominator of the product of prime indices of n divided by the sum of prime indices of n, n &gt; 1.
 * @author Gregory Morse
 */
public class A326154 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A326154() {
    super(2, (n, v) -> {
      final Z s = v[0];
      final Z p = v[1];
      return new Q(p, s).den();
    }, "", new A056239().skip(), new A003963().skip());
  }
}
