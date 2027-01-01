package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A341288 Square array T(n, k), read by antidiagonals, n, k &gt;= 0; T(n, k) = XOR_{u in B(n), v in B(k)} 2^(u XOR v) where XOR denotes the bitwise XOR operator and B(n) gives the exponents in expression for n as a sum of powers of 2.
 * @author Gregory Morse
 */
public class A341288 extends LambdaTriangle {

  static Z product(final Z n, final Z k) {
    Z res = Z.ZERO;
    for (int i = 0; i < n.bitLength(); ++i) {
      if (n.testBit(i)) {
        for (int j = 0; j < k.bitLength(); ++j) {
          if (k.testBit(j)) {
            res = res.xor(Z.ONE.shiftLeft(i ^ j));
          }
        }
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A341288() {
    super(0, (n, k) -> product(Z.valueOf(n - k), Z.valueOf(k)));
  }
}
