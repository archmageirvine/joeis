package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A362370 Triangle read by rows. T(n, k) = ([x^k] P(n, x)) // k! where P(n, x) = Sum_{k=1..n} P(n - k, x) * x if n &gt;= 1 and P(0, x) = 1. The notation 's // t' means integer division and is a shortcut for 'floor(s/t)'.
 * @author Gregory Morse
 */
public class A362370 extends LambdaTriangle {

  /** Construct the sequence. */
  public A362370() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Binomial.binomial(n - 1, k - 1).divide(Functions.FACTORIAL.z(k)));
  }
}
