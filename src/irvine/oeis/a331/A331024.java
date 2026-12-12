package irvine.oeis.a331;

import irvine.math.q.Q;
import irvine.oeis.a001.A001055;
import irvine.oeis.a045.A045778;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A331024 Denominator: factorizations divided by strict factorizations A001055(n)/A045778(n).
 * @author Gregory Morse
 */
public class A331024 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A331024() {
    super(1, (n, v) -> new Q(v[0], v[1]).den(), "", new A001055(), new A045778());
  }
}
