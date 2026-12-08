package irvine.oeis.a172;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A172306 a(n) = A172304(n)/2.
 * @author Gregory Morse
 */
public class A172306 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172306() {
    super(0, new A172304(), v -> v.divide2());
  }
}
