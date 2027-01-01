package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A341693 Numbers k whose sum of digits divides sigma(k)-k.
 * @author Gregory Morse
 */
public class A341693 extends FilterSequence {

  /** Construct the sequence. */
  public A341693() {
    super(1, new A000027(), k -> Functions.SIGMA1.z(k).subtract(k).mod(Functions.DIGIT_SUM.z(k)).isZero());
  }
}
