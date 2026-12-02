package irvine.oeis.a082;

import irvine.oeis.a002.A002884;
import irvine.oeis.a070.A070731;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A082877 a(n) = A002884(n) / A070731(n).
 * @author Gregory Morse
 */
public class A082877 extends PairTransformSequence {

  /** Construct the sequence. */
  public A082877() {
    super(1, new A002884().skip(1), new A070731(), (n, u, v) -> u.divide(v));
  }
}
