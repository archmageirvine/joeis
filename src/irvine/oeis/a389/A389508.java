package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A389508 Number of integer compositions of n with no maximal runs of the form (k)^k for any k.
 * @author Gregory Morse
 */
public class A389508 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A389508() {
    super(0, (p, k) -> k != p ? Z.ONE : Z.ZERO);
  }
}
