package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A389512 Number of integer compositions of n whose maximal runs R all satisfy length(R) &lt; first(R).
 * @author Gregory Morse
 */
public class A389512 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A389512() {
    super(0, (part, len) -> len < part ? Z.ONE : Z.ZERO);
  }
}
