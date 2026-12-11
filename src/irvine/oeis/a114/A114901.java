package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A114901 Number of compositions of n such that each part is adjacent to an equal part.
 * @author Gregory Morse
 */
public class A114901 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A114901() {
    super(0, (p, k) -> k >= 2 ? Z.ONE : Z.ZERO);
  }
}
