package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A382182 Lexicographically earliest increasing sequence starting with a(0) = 1 such that the polynomial which interpolates the first k values has degree k-1 and only integer coefficients.
 * @author Gregory Morse
 */
public class A382182 extends LambdaSequence {

  /** Construct the sequence. */
  public A382182() {
    super(0, n -> Integers.SINGLETON.sum(0, n, k -> Binomial.binomial(n, k)
      .multiply(Functions.FACTORIAL.z(k)).multiply(k > 2 && k % 3 == 1 ? -1 : 1)));
  }
}
