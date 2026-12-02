package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A349240 a(n) = n - (reversal of digits in the Zeckendorf representation of n).
 * @author Gregory Morse
 */
public class A349240 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A349240() {
    super(0, new A349238(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
