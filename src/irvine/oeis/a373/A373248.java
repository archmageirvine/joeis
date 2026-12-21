package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.a181.A181819;
import irvine.oeis.a324.A324198;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A373248 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; gcd(i,A181819(i)) = gcd(j,A181819(j)) and gcd(i,A276086(i)) = gcd(j,A276086(j)), for all i, j &gt;= 1, where A181819 is the prime shadow of n, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A373248 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373248() {
    super(1, new SimpleTransformSequence(1, new A181819(), (n, v) -> v.gcd(Z.valueOf(n))), new A324198().skip(1));
  }
}
