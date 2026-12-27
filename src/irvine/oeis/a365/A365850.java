package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A365850 Numbers k for which k^2 + (k')^2 is a square, where k' is the arithmetic derivative of k (A003415).
 * @author Gregory Morse
 */
public class A365850 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A365850() {
    super(1, 0, k -> Z.valueOf(k).square().add(Functions.ARD.z(k).square()).isSquare());
  }
}
