package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A384125 Array read by antidiagonals: T(n,m) is the number of edges in the n X m rook graph K_n X K_m.
 * @author Gregory Morse
 */
public class A384125 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A384125() {
    super(1, 1, 1, 1, (n, m) -> Functions.BINOMIAL.z(Z.valueOf(m), Z.TWO).multiply(n).add(Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO).multiply(m)));
  }
}
