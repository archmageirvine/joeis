package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366293 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A365711(i) = A365711(j) for all i, j &gt;= 1, where A365711 is the Dirichlet inverse of balanced ternary enumeration of integers (A117966).
 * @author Gregory Morse
 */
public class A366293 extends RestrictedGrowthTransformSequence {

  // A117966 replaces every ternary digit 2 by -1.
  private static long balanced(final long n) {
    return n == 0 ? 0 : 3 * balanced(n / 3) + (n % 3 == 2 ? -1 : n % 3);
  }

  /** Construct the sequence. */
  public A366293() {
    super(1, new DirichletInverseSequence(new LambdaSequence(1, n -> Z.valueOf(balanced(n)))));
  }
}
