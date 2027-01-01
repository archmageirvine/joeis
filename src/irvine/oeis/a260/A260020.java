package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A260020 Numbers n such that 2*phi(n) = phi(2*sigma(n)).
 * @author Gregory Morse
 */
public class A260020 extends FilterSequence {

  /** Construct the sequence. */
  public A260020() {
    super(1, new A000027(), n -> Functions.PHI.z(n).multiply2().equals(Functions.PHI.z(Functions.SIGMA1.z(n).multiply2())));
  }
}
