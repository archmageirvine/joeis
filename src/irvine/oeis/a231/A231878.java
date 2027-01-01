package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A231878 Numbers k such that bigomega(k)^2 (cf. A001222) divides k.
 * @author Gregory Morse
 */
public class A231878 extends FilterSequence {

  /** Construct the sequence. */
  public A231878() {
    super(1, new A000027().skip(1), k -> k.mod(Functions.BIG_OMEGA.z(k).square()).isZero());
  }
}
