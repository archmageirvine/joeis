package irvine.oeis.a295;

import irvine.math.z.Z;
import irvine.oeis.a296.A296099;
import irvine.oeis.transform.BinaryStreamTransform;

/**
 * A295907 a(n) = SumXOR_{k=1..n} A296099(k), where SumXOR is the analog of summation under the binary XOR operation.
 * @author Gregory Morse
 */
public class A295907 extends BinaryStreamTransform {

  /** Construct the sequence. */
  public A295907() {
    super(1, new A296099(), true, Z::xor, x -> x);
  }
}
