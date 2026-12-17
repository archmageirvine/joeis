package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a278.A278221;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322814 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(2) = -1, f(n) = 0 if n is an odd prime, and f(n) = A278221(n) for all other numbers.
 * @author Gregory Morse
 */
public class A322814 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322814() {
    super(1, new SimpleTransformSequence(1, new A278221(), (n, v) -> n == 2 ? Z.NEG_ONE : n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v));
  }
}
