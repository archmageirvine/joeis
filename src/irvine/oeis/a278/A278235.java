package irvine.oeis.a278;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a275.A275735;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278235 Filter-sequence for factorial base (digit levels): Least number with the same prime signature as A275735(n).
 * @author Gregory Morse
 */
public class A278235 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278235() {
    super(0, DirectSequence.create(new A046523()), new A275735());
  }
}
