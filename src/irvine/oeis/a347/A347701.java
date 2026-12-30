package irvine.oeis.a347;

import irvine.oeis.PrependSequence;
import irvine.oeis.a159.A159920;

/**
 * A347701 Rightmost diagonal of A347700.
 * @author Gregory Morse
 */
public class A347701 extends PrependSequence {

  /** Construct the sequence. */
  public A347701() {
    super(1, new A159920(), 2);
  }
}
