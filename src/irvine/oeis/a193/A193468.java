package irvine.oeis.a193;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193468 a(n) = A193466(n)/n for n&gt;=1.
 * @author Gregory Morse
 */
public class A193468 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A193468() {
    super(1, new A193466().skip(1), (n, t) -> t.divide(n));
  }
}
