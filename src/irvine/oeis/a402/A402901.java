package irvine.oeis.a402;

import irvine.oeis.a384.A384628;
import irvine.oeis.a399.A399878;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A402901 a(n) = Sum_{k=1..n} gcd(ceiling(n/k), n).
 * @author Gregory Morse
 */
public class A402901 extends PairTransformSequence {

  /** Construct the sequence. */
  public A402901() {
    super(1, new A384628(), new A399878(), (n, u, v) -> u.add(v));
  }
}
