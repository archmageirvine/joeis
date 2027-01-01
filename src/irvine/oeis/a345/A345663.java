package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A345663 Numbers k such that A001414(k) is divisible by A007953(k).
 * @author Gregory Morse
 */
public class A345663 extends FilterSequence {

  /** Construct the sequence. */
  public A345663() {
    super(1, new A000027(), n -> Functions.SOPFR.z(n).mod(Functions.DIGIT_SUM.z(n)).isZero());
  }
}
