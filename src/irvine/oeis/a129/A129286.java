package irvine.oeis.a129;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A129286 a(n) = A129152(n) / 5^5, where A129152 is the trajectory of 5^6 under A003415, the arithmetic derivative.
 * @author Gregory Morse
 */
public class A129286 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A129286() {
    super(0, new A129152(), n -> n.divide(3125));
  }
}
