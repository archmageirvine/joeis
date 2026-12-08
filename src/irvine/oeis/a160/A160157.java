package irvine.oeis.a160;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A160157 a(n) = 2*A160120(n).
 * @author Gregory Morse
 */
public class A160157 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A160157() {
    super(new A160120(), v -> v.multiply2());
  }
}
