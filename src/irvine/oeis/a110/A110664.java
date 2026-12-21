package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110664 Triangle read by rows: T(n,k)=sum(bigomega(j),j=k..n) (1&lt;=k&lt;=n), where bigomega(j) is the number of prime divisors of j, counted with multiplicities.
 * @author Gregory Morse
 */
public class A110664 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110664() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(k, n, j -> Functions.BIG_OMEGA.z(j)));
  }
}
