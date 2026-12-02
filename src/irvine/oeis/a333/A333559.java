package irvine.oeis.a333;

import irvine.oeis.a079.A079854;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A333559 Lexicographically earliest infinite sequence of positive terms such that for any two distinct nonempty intervals, say [t, u] and [v, w], a(t) * ... * a(u) &lt;&gt; a(v) * ... * a(w).
 * @author Gregory Morse
 */
public class A333559 extends PairTransformSequence {

  /** Construct the sequence. */
  public A333559() {
    super(1, new A079854().skip(2), new A079854().skip(1), (n, u, v) -> u.divide(v));
  }
}
