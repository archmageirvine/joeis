package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.transform.BinaryStreamTransform;

/**
 * A235263 a(n) = A235262(n) XOR A235262(n+1), where XOR stands for the binary XOR operator.
 * @author Gregory Morse
 */
public class A235263 extends BinaryStreamTransform {

  /** Construct the sequence. */
  public A235263() {
    super(1, new A235262(), false, Z::xor, x -> x);
  }
}
