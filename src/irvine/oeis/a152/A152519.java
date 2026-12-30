package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a064.A064413;

/**
 * A152519 Numbers k such that 2*A064413(k) = 3*k.
 * @author Gregory Morse
 */
public class A152519 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A152519() {
    super(1, 1, new A064413(), (n, t) -> t.multiply2().equals(Z.valueOf(3L * n)));
  }
}
