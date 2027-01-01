package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156348 Triangle T(n,k) read by rows. Column of Pascal's triangle interleaved with k-1 zeros.
 * @author Gregory Morse
 */
public class A156348 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156348() {
    super(1, 1, 1, (n, k) -> n % k == 0 ? Functions.BINOMIAL.z(n / k + k - 2, k - 1) : Z.ZERO);
  }
}
