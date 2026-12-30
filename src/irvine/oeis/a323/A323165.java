package irvine.oeis.a323;

import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A323165 Ordinal transform of A323075 (and also of A323164).
 * @author Gregory Morse
 */
public class A323165 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A323165() {
    super(1, new A323075());
  }
}
