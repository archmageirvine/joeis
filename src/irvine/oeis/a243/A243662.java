package irvine.oeis.a243;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A243662 Triangle read by rows: the reversed x = 1+q Narayana triangle at m=2.
 * @author Gregory Morse
 */
public class A243662 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A243662() {
    super(1, 1, 1, 1, n -> n,
      (n, k) -> Binomial.binomial(3L * n + 1 - k, n - k).multiply(Binomial.binomial(n, k - 1)).divide(n));
  }
}
