package irvine.oeis.a391;

import irvine.oeis.a000.A000005;
import irvine.oeis.a327.A327527;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A391074 a(n) is the number of nonuniform divisors of n.
 * @author Gregory Morse
 */
public class A391074 extends PairTransformSequence {

  /** Construct the sequence. */
  public A391074() {
    super(1, new A000005(), new A327527(), (n, u, v) -> u.subtract(v));
  }
}
