package irvine.oeis.a215;

import irvine.oeis.a208.A208773;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A215336 Cyclically smooth Lyndon words with 4 colors.
 * @author Gregory Morse
 */
public class A215336 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A215336() {
    super(1, new A208773(), 0);
    super.next(); // Skip the term at 0.
  }
}
