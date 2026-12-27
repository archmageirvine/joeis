package irvine.oeis.a215;

import irvine.oeis.a208.A208774;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A215337 Cyclically smooth Lyndon words with 5 colors.
 * @author Gregory Morse
 */
public class A215337 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A215337() {
    super(1, new A208774(), 0);
    super.next(); // Skip the term at 0.
  }
}
