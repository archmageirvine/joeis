package irvine.oeis.a332;

import irvine.oeis.a003.A003557;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A332827 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A003557(A332824(n)) for all other numbers, except f(1) = 0.
 * @author Gregory Morse
 */
public class A332827 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A332827() {
    super(1, new DirectTransformSequence(2, new A003557(), new A332824()).prepend(0));
  }
}
