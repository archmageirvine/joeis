package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a006.A006370;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322973 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(1) = 0, f(n) = -1 if n is an odd prime, and f(n) = A006370(n) for all other numbers.
 * @author Gregory Morse
 */
public class A322973 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322973() {
    super(1, new SimpleTransformSequence(1, new A006370().skip(1), (n, v) -> n == 1 ? Z.ZERO : n > 2 && Z.valueOf(n).isPrime() ? Z.NEG_ONE : v));
  }
}
