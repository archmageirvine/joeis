package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A379000 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = 0 if n is prime &gt; 5, with f(n) = n for all other n.
 * @author Gregory Morse
 */
public class A379000 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A379000() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n > 5 && Z.valueOf(n).isPrime() ? 0 : n)));
  }
}
