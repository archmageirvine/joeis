package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359947 a(n) = n XOR A359946(n) (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A359947 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359947() {
    super(1, new A359946(), (n, k) -> Z.valueOf(n).xor(k));
  }
}
