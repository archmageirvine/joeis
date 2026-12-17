package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A322809 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = -1 if n is an odd prime, and f(n) = floor(n/2) for all other numbers.
 * @author Gregory Morse
 */
public class A322809 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322809() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n > 2 && Z.valueOf(n).isPrime() ? -1 : n / 2)));
  }
}
