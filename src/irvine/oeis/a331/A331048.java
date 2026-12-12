package irvine.oeis.a331;

import irvine.math.q.Q;
import irvine.oeis.a001.A001055;
import irvine.oeis.a045.A045778;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A331048 Nearest integer to A001055(n)/A045778(n), where A001055 is factorizations and A045778 is strict factorizations.
 * @author Gregory Morse
 */
public class A331048 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A331048() {
    super(1, (n, v) -> new Q(v[0], v[1]).bankersRound(), "", new A001055(), new A045778());
  }
}
