package irvine.oeis.a331;

import irvine.math.q.Q;
import irvine.oeis.a001.A001055;
import irvine.oeis.a045.A045778;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A331023 Numerator of number of factorizations of n divided by number of strict factorizations of n A001055(n)/A045778(n).
 * @author Gregory Morse
 */
public class A331023 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A331023() {
    super(1, (n, v) -> new Q(v[0], v[1]).num(), "", new A001055(), new A045778());
  }
}
