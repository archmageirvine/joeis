package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284560 a(n) = n minus (LCM of run lengths in binary representation of n) = n - A284559(n).
 * @author Gregory Morse
 */
public class A284560 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284560() {
    super(1, new A284559().skip(), (k, n) -> Z.valueOf(k).subtract(n));
  }
}
