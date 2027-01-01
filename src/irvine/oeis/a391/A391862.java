package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A391862 Numbers k that are coprime to A276085(k), where A276085 is the primorial base log-function.
 * @author Gregory Morse
 */
public class A391862 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A391862() {
    super(1, 1, n -> Functions.PRIMORIAL_BASE_LOG.z(n).gcd(Z.valueOf(n)).isOne());
  }
}
