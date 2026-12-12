package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A232394 The number of compositions of n with no more than 3 consecutive identical parts (summands).
 * @author Gregory Morse
 */
public class A232394 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A232394() {
    super(0, (p, k) -> k <= 3 ? Z.ONE : Z.ZERO);
  }
}
