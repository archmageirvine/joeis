package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A132628 Numbers k for which the sum of their digits divides sigma(k).
 * @author Gregory Morse
 */
public class A132628 extends FilterSequence {

  /** Construct the sequence. */
  public A132628() {
    super(1, new A000027(), k -> Functions.SIGMA1.z(k).mod(Functions.DIGIT_SUM.z(k)).isZero());
  }
}
