package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.a181.A181819;
import irvine.oeis.a324.A324198;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A373251 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A181819(i) = A181819(j), i mod A181819(i) = j mod A181819(j), and gcd(i,A276086(i)) = gcd(j,A276086(j)), for all i, j &gt;= 1, where A181819 is the prime shadow of n, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A373251 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373251() {
    super(1, new A181819(), new SimpleTransformSequence(1, new A181819(), (n, v) -> Z.valueOf(n).mod(v)), new A324198().skip(1));
  }
}
