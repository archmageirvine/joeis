package irvine.oeis.a255;

import irvine.oeis.a064.A064664;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A255482 a(n) = A064664(n)-A255479(n).
 * @author Gregory Morse
 */
public class A255482 extends PairTransformSequence {

  /** Construct the sequence. */
  public A255482() {
    super(1, new A064664(), new A255479(), (n, u, v) -> u.subtract(v));
  }
}
