package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a003.A003958;

/**
 * A307579 Numbers k such that A003958(k) does not divide phi(k).
 * @author Gregory Morse
 */
public class A307579 extends FilterSequence {

  private static final A003958 F = new A003958();

  /** Construct the sequence. */
  public A307579() {
    super(1, new A000027(), n -> !Functions.PHI.z(n).mod(F.a(n)).isZero());
  }
}
