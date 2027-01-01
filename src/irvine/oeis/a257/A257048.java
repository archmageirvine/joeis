package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A257048 Numbers n for which the sum of their prime factors (with repetition) divides the Euler totient function.
 * @author Gregory Morse
 */
public class A257048 extends FilterSequence {

  /** Construct the sequence. */
  public A257048() {
    super(1, new A000027(), n -> !n.isOne() && Functions.PHI.z(n).mod(Functions.SOPFR.z(n)).isZero());
  }
}
