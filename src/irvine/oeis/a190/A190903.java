package irvine.oeis.a190;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A190903 a(n) = Product_{k in M_n} k, M_n = {k | 1 &lt;= k &lt;= 3n and k mod 3 = n mod 3}.
 * @author Gregory Morse
 */
public class A190903 extends LambdaSequence {

  /** Construct the sequence. */
  public A190903() {
    super(0, n ->
      Integers.SINGLETON.product(1, Z.THREE.multiply(n).longValueExact(), k -> Z.valueOf(k)
        .mod(Z.THREE).equals(Z.valueOf(n).mod(Z.THREE)) ? Z.valueOf(k) : Z.ONE));
  }
}
