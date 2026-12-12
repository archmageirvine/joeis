package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A353428 Number of integer compositions of n with all parts and all run-lengths &gt; 2.
 * @author Gregory Morse
 */
public class A353428 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A353428() {
    super(0, (p, k) -> p > 2 && k > 2 ? Z.ONE : Z.ZERO);
  }
}
