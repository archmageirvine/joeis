package irvine.oeis.a176;

import irvine.oeis.a027.A027760;
import irvine.oeis.a174.A174727;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A176493 A091137(n)/(n+1).
 * @author Gregory Morse
 */
public class A176493 extends PairTransformSequence {

  /** Construct the sequence. */
  public A176493() {
    super(0, new A174727(), new A027760(), (n, u, v) -> u.divide(v));
  }
}
