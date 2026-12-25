package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088487 a(n) = Sum_{k=1..8} floor(A254864(n,k)/A254864(n-1,k)), where A254864(n,k) = n! / (n-floor(n/3^k))!.
 * @author Gregory Morse
 */
public class A088487 extends LambdaSequence {

  /** Construct the sequence. */
  public A088487() {
    super(2, n -> Z.valueOf(n - 1).multiply(Math.min(8, Functions.VALUATION.l(n, 3))).add(8));
  }
}
