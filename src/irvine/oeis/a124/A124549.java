package irvine.oeis.a124;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A124549 Derived from a diagonal of rectangular table A124540: a(n) = A124540(n+1,n)/(n+1).
 * @author Gregory Morse
 */
public class A124549 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A124549() {
    super(0, new A124548(), (n, v) -> v.divide(n + 1L));
  }
}
