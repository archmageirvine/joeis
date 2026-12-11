package irvine.oeis.a095;

import irvine.oeis.a068.A068092;
import irvine.oeis.a068.A068093;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A095864 Largest n-digit triangular number.
 * @author Gregory Morse
 */
public class A095864 extends PairTransformSequence {

  /** Construct the sequence. */
  public A095864() {
    super(1, new A068092().skip(), new A068093().skip(), (n, u, v) -> v.subtract(u));
  }
}
