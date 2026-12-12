package irvine.oeis.a257;

import irvine.oeis.a218.A218542;
import irvine.oeis.a218.A218543;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A257259 a(n) = A218542(n) - A218543(n).
 * @author Gregory Morse
 */
public class A257259 extends PairTransformSequence {

  /** Construct the sequence. */
  public A257259() {
    super(0, new A218542(), new A218543(), (n, u, v) -> u.subtract(v));
  }
}
