package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A328838 Numbers such that in the primorial base expansion of their squares only even digits appear.
 * @author Gregory Morse
 */
public class A328838 extends FilterSequence {

  /** Construct the sequence. */
  public A328838() {
    super(1, new A001477(), n -> PrimorialDigits.digits(n.square()).stream().noneMatch(Z::isOdd));
  }
}
