package irvine.oeis.a292;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292939 Odd numbers k such that A292270((k-1)/2) is a square.
 * @author Gregory Morse
 */
public class A292939 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292939() {
    super(new A292938(), k -> k.multiply2().add(1));
  }
}
