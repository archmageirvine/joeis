package irvine.oeis.a113;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A113964 a(n) = (A113963(n)) + (A113963(n+1)).
 * @author Gregory Morse
 */
public class A113964 extends PairTransformSequence {

  /** Construct the sequence. */
  public A113964() {
    super(1, new A113963(), new A113963().skip(), (n, u, v) -> u.add(v));
  }
}
