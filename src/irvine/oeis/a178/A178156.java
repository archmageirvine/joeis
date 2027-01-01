package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A178156 Numbers m such that (m-1)! is not divisible by m^2.
 * @author Gregory Morse
 */
public class A178156 extends FilterSequence {

  /** Construct the sequence. */
  public A178156() {
    super(1, new A000027(), k -> !Functions.FACTORIAL.z(k.subtract(1)).mod(k.square()).isZero());
  }
}
