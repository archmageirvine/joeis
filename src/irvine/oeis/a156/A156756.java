package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a196.A196564;

/**
 * A156756 Primes not containing exactly two odd digits.
 * @author Gregory Morse
 */
public class A156756 extends FilterSequence {

  private static final A196564 ODD_DIGITS = new A196564();

  /** Construct the sequence. */
  public A156756() {
    super(1, new A000040(), p -> !ODD_DIGITS.a(p).equals(Z.TWO));
  }
}
