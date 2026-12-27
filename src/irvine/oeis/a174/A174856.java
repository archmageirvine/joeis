package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A174856 Square array read by antidiagonals up. Redheffer type matrix. T(1,1)=1 and T(n,1) = A049240.
 * @author Gregory Morse
 */
public class A174856 extends LambdaArray {

  /** Construct the sequence. */
  public A174856() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(n == 1 || (k == 1 ? !Z.valueOf(n).isSquare() : n % k == 0) ? 1 : 0));
  }
}
