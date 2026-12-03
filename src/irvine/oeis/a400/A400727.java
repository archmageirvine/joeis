package irvine.oeis.a400;

import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005061;
import irvine.oeis.a006.A006530;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A400727 Greatest prime factor of 4^n - 3^n.
 * @author Gregory Morse
 */
public class A400727 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A400727() {
    super(2, DirectSequence.create(new A006530()), new A005061());
  }
}
