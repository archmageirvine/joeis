package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331635 Numbers m such that -m^2 == m (mod sigma(m)) where sigma = A000203.
 * @author Gregory Morse
 */
public class A331635 extends FilterSequence {

  /** Construct the sequence. */
  public A331635() {
    super(1, new A000027(), k -> k.multiply(k.add(1)).mod(Functions.SIGMA1.z(k)).isZero());
  }
}
