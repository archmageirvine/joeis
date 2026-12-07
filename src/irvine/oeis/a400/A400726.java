package irvine.oeis.a400;

import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005061;
import irvine.oeis.a020.A020639;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A400726 Least prime factor of 4^n - 3^n.
 * @author Gregory Morse
 */
public class A400726 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A400726() {
    super(2, DirectSequence.create(new A020639()), new A005061());
  }
}
