package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A326202 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = 0 if n &gt; 2 and gcd(n,sigma(n)) = 1, with f(n) = n for all other numbers.
 * @author Gregory Morse
 */
public class A326202 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A326202() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n > 2 && Functions.GCD.l(n, Functions.SIGMA1.l(n)) == 1 ? 0 : n)));
  }
}
