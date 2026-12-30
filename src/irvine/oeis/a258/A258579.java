package irvine.oeis.a258;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A258579 Triangle read by rows: T(n,k) = number of partial idempotent mappings (of an n-chain) with (right) waist exactly k.
 * @author Gregory Morse
 */
public class A258579 extends LambdaTriangle {

  /** Construct the sequence. */
  public A258579() {
    super(0, (n, k) -> k == 0 ? Z.ONE : Integers.SINGLETON.sum(1, k,
      j -> Binomial.binomial(k - 1, j - 1).multiply(Z.valueOf(j + 1).pow(n - j))));
  }
}
