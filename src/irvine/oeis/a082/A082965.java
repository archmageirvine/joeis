package irvine.oeis.a082;

import irvine.oeis.a000.A000252;
import irvine.oeis.a065.A065558;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A082965 a(n) = A000252(n) / A065558(n).
 * @author Gregory Morse
 */
public class A082965 extends PairTransformSequence {

  /** Construct the sequence. */
  public A082965() {
    super(1, new A000252(), new A065558(), (n, u, v) -> u.divide(v));
  }
}
