package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.transform.BinaryStreamTransform;

/**
 * A352723 a(n) = A352722(n) AND A352722(n+1) (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A352723 extends BinaryStreamTransform {

  /** Construct the sequence. */
  public A352723() {
    super(1, new A352722(), false, Z::and, x -> x);
  }
}
