package irvine.oeis.a255;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A255069 First differences of A255071.
 * @author Gregory Morse
 */
public class A255069 extends PairTransformSequence {

  /** Construct the sequence. */
  public A255069() {
    super(1, new A255071(), new A255071().skip(), (n, u, v) -> v.subtract(u));
  }
}
