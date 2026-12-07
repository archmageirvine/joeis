package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003714;
import irvine.oeis.a022.A022290;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A349238 Reverse the digits in the Zeckendorf representation of n (A189920).
 * @author Sean A. Irvine
 */
public class A349238 extends SimpleTransformSequence {

  private static final DirectSequence A022290 = new A022290();

  /** Construct the sequence. */
  public A349238() {
    super(1, new A003714(), k -> A022290.a(Functions.REVERSE.z(2, k)));
  }
}
