package irvine.oeis.a131;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131121 a(n) = A131120(n+1)/n.
 * @author Gregory Morse
 */
public class A131121 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131121() {
    super(1, new A131120().skip(1), (n, v) -> v.divide(n));
  }
}
