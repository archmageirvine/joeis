package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A221877 Triangle read by rows: T(n,k) = number of order-preserving or order-reversing full contraction mappings (of an n-chain) with height exactly k.
 * @author Gregory Morse
 */
public class A221877 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A221877() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).equals(Z.ONE) ? Z.valueOf(n) : Z.valueOf(n).subtract(k).add(1).multiply(2).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))));
  }
}
