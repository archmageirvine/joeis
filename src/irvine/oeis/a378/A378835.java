package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a366.A366207;

/**
 * A378835 Numbers with the median of the digits equal to the digital root.
 * @author Gregory Morse
 */
public class A378835 extends A366207 {

  /** Construct the sequence. */
  public A378835() {
    super((n, m) -> m == (n.isZero() ? 0 : 2 * (1 + n.subtract(1).mod(Z.NINE).intValue())));
  }
}
