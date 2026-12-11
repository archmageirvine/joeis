package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A353400 Number of integer compositions of n with all run-lengths &gt; 2.
 * @author Gregory Morse
 */
public class A353400 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A353400() {
    super(0, (p, k) -> k > 2 ? Z.ONE : Z.ZERO);
  }
}
