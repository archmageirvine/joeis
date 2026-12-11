package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A353508 Number of integer compositions of n with no ones or runs of length 1.
 * @author Gregory Morse
 */
public class A353508 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A353508() {
    super(0, (p, k) -> p > 1 && k > 1 ? Z.ONE : Z.ZERO);
  }
}
