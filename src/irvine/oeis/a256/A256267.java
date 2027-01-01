package irvine.oeis.a256;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256267 a(n) = A256017(n)/n.
 * @author Gregory Morse
 */
public class A256267 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256267() {
    super(1, new A256017(), (n, v) -> v.divide(n));
  }
}
