package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A333638 Numbers m such that (m * sigma(m)) / tau(m) is an integer k.
 * @author Gregory Morse
 */
public class A333638 extends FilterSequence {

  /** Construct the sequence. */
  public A333638() {
    super(1, new A000027(), k -> k.multiply(Functions.SIGMA1.z(k)).mod(Functions.SIGMA0.z(k)).isZero());
  }
}
