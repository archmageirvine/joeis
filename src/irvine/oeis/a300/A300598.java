package irvine.oeis.a300;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A300598 a(n) = A300591(n) / n for n&gt;=1.
 * @author Gregory Morse
 */
public class A300598 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A300598() {
    super(1, new A300591(), (n, k) -> k.divide(n));
  }
}
