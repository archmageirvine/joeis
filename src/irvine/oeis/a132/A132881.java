package irvine.oeis.a132;

import irvine.oeis.a000.A000005;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A132881 a(n) is the number of isolated divisors of n.
 * @author Gregory Morse
 */
public class A132881 extends PairTransformSequence {
  /** Construct the sequence. */
  public A132881() {
    super(1, new A000005(), new A132747(), (n, u, v) -> u.subtract(v));
  }
}
