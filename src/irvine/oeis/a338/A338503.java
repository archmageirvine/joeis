package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.transform.BinaryStreamTransform;

/**
 * A338503 a(n) is the square root of A338502(1) XOR ... XOR A338502(n) (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A338503 extends BinaryStreamTransform {

  /** Construct the sequence. */
  public A338503() {
    super(1, new A338502(), true, Z::xor, Z::sqrt);
  }
}
