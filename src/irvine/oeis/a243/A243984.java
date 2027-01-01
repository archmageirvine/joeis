package irvine.oeis.a243;

import irvine.oeis.a000.A000203;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A243984 Sum of non-twin divisors of n.
 * @author Gregory Morse
 */
public class A243984 extends PairTransformSequence {

  /** Construct the sequence. */
  public A243984() {
    super(1, new A000203(), new A243983(), (n, s, t) -> s.subtract(t));
  }
}
