package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A349239 a(n) = n + (reversal of digits in the Zeckendorf representation of n).
 * @author Gregory Morse
 */
public class A349239 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A349239() {
    super(0, new A349238(), (n, v) -> Z.valueOf(n).add(v));
  }
}
