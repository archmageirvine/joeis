package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A096132 Triangle read by rows in which the r-th term of the n-th row is C(n^r,r*n), where r = 1 to n.
 * @author Gregory Morse
 */
public class A096132 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A096132() {
    super(1, 1, 1, (n, r) -> Functions.BINOMIAL.z(Z.valueOf(n).pow(r), Z.valueOf(r).multiply(n)));
  }
}
