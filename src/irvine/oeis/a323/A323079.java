package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a060.A060681;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323079 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = -1 if n is an odd prime, and f(n) = A060681(n) for all other numbers.
 * @author Gregory Morse
 */
public class A323079 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323079() {
    super(1, new SimpleTransformSequence(1, new A060681(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.NEG_ONE : v));
  }
}
