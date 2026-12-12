package irvine.oeis.a113;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A113965 a(n) = (A113963(n)) - (A113963(n+1)).
 * @author Gregory Morse
 */
public class A113965 extends PairTransformSequence {

  /** Construct the sequence. */
  public A113965() {
    super(1, new A113963(), new A113963().skip(), (n, u, v) -> u.subtract(v));
  }
}
