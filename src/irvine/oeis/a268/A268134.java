package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;

/**
 * A268134 If a(n) is squarefree (and n &gt; 1), then a(n+1) = a(n) + a(n-1), else a(n+1) is the smallest positive integer not occurring earlier.
 * @author Gregory Morse
 */
public class A268134 extends A268131 {

  @Override
  protected boolean useSum(final Z n) {
    return Predicates.SQUARE_FREE.is(n);
  }
}
