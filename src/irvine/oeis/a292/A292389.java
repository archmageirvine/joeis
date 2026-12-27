package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.transform.BinaryStreamTransform;

/**
 * A292389 a(n) = SumXOR_{k=1..n} A292388(k) (where SumXOR is the analog of summation under the binary XOR operation).
 * @author Gregory Morse
 */
public class A292389 extends BinaryStreamTransform {

  /** Construct the sequence. */
  public A292389() {
    super(1, new A292388(), true, Z::xor, x -> x);
  }
}
