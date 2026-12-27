package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.transform.BinaryStreamTransform;

/**
 * A367264 a(n) = A367262(0) XOR ... XOR A367262(n) (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A367264 extends BinaryStreamTransform {

  /** Construct the sequence. */
  public A367264() {
    super(0, new A367262(), true, Z::xor, x -> x);
  }
}
