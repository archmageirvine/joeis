package irvine.oeis.a278;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a275.A275734;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278234 Filter-sequence for factorial base (digit slopes): Least number with the same prime signature as A275734(n).
 * @author Gregory Morse
 */
public class A278234 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278234() {
    super(0, DirectSequence.create(new A046523()), new A275734());
  }
}
