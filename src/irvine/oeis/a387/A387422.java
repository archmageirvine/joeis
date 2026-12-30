package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A387422 The length of the maximal common prefix of the binary expansions of n and sigma(n), where sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A387422 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A387422() {
    super(1, new A387423(), (n, t) -> Z.valueOf(Integer.SIZE - Integer.numberOfLeadingZeros(n)).subtract(t));
  }
}
