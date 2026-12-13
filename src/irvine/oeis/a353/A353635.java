package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003958;
import irvine.oeis.a006.A006872;

/**
 * A353635 Numbers k such that phi(k) = phi(sigma(k)) and A003958(k) = A003958(sigma(k)).
 * @author Gregory Morse
 */
public class A353635 extends FilterSequence {

  private static final A003958 WEIGHT = new A003958();

  /** Construct the sequence. */
  public A353635() {
    super(1, new A006872(), n -> WEIGHT.a(n).equals(WEIGHT.a(Functions.SIGMA1.z(n))));
  }
}
