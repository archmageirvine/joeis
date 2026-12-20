package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A173038 a(n) = (1/4)*(n^2 - 5*n + 2)*(n-2)! + 1.
 * @author Georg Fischer
 */
public class A173038 extends LambdaSequence {

  /** Construct the sequence. */
  public A173038() {
    super(2, n -> Functions.FACTORIAL.z(n - 2).multiply(n * (n - 5) + 2).divide(4).add(1));
  }
}
