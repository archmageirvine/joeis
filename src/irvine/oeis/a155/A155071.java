package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a196.A196564;

/**
 * A155071 Primes with two odd digits.
 * @author Gregory Morse
 */
public class A155071 extends FilterSequence {

  private static final A196564 ODD_DIGITS = new A196564();

  /** Construct the sequence. */
  public A155071() {
    super(1, new A000040(), p -> ODD_DIGITS.a(p).equals(Z.TWO));
  }
}
