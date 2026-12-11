package irvine.oeis.a330;

import irvine.math.q.Q;
import irvine.oeis.a000.A000009;
import irvine.oeis.a000.A000041;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A330995 Denominator P(n)/Q(n) = A000041(n)/A000009(n).
 * @author Gregory Morse
 */
public class A330995 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A330995() {
    super(0, (n, v) -> new Q(v[0], v[1]).den(), "", new A000041(), new A000009());
  }
}
