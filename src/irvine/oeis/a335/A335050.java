package irvine.oeis.a335;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A335050 Array read by descending antidiagonals, T(n,k) is the number of nodes in the pill tree with initial conditions (n,k), for n and k &gt;= 0.
 * @author Gregory Morse
 */
public class A335050 extends LambdaArray {

  /** Construct the sequence. */
  public A335050() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, n, j -> Binomial.binomial(2L * j + k + 2, j + 1)
      .subtract(Binomial.binomial(2L * j + k + 2, j))));
  }
}
