package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A370075 Iterated partial sums of Euler totient function (A000010). Square array read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A370075 extends LambdaTriangle {

  /** Construct the sequence. */
  public A370075() {
    super(1, (n, k) -> k == 0 ? Functions.PHI.z(n + 1)
      : Integers.SINGLETON.sum(1, n - k + 1, i -> Functions.BINOMIAL.z(n - i, k - 1).multiply(Functions.PHI.z(i))));
  }
}
