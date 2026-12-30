package irvine.oeis.a344;

import irvine.oeis.a091.A091732;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A344772 Ordinal transform of infinitary phi, A091732.
 * @author Gregory Morse
 */
public class A344772 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A344772() {
    super(1, new A091732());
  }
}
