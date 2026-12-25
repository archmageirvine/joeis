package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A290125 Square array read by antidiagonals T(n,k) = sigma(k + n) - sigma(k) - n, with n&gt;=0 and k&gt;=1.
 * @author Gregory Morse
 */
public class A290125 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A290125() {
    super(0, 0, 1, -1, (n, k) -> Functions.SIGMA1.z(Z.valueOf(k).add(n)).subtract(Functions.SIGMA1.z(Z.valueOf(k))).subtract(n));
  }
}
