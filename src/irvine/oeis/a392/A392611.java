package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a381.A381035;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A392611 Numbers whose least significant nonzero digit is 1 in the primorial base representation (A049345), and that have also a digit larger than 1.
 * @author Gregory Morse
 */
public class A392611 extends FilterSequence {

  /** Construct the sequence. */
  public A392611() {
    super(1, new A381035(), n -> PrimorialDigits.digits(n).stream().anyMatch(d -> d.compareTo(Z.ONE) > 0));
  }
}
