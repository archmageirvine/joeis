package irvine.oeis.a358;

import irvine.oeis.a000.A000720;
import irvine.oeis.a171.A171896;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A358401 Difference in number of 0's in first n terms of Van Eck's sequence and number of primes less than or equal to n.
 * @author Gregory Morse
 */
public class A358401 extends PairTransformSequence {

  /** Construct the sequence. */
  public A358401() {
    super(1, new A000720(), new A171896(), (n, u, v) -> v.subtract(u));
  }
}
