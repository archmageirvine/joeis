package irvine.oeis.a140;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A140335 Smallest number greater than a(n-1) that, when adding the reciprocals of all the terms up to it, the sum is &lt;= 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A140335 extends FiniteSequence {

  /** Construct the sequence. */
  public A140335() {
    super(1, FINITE, new Z[0]);
    Q remaining = Q.THREE;
    Z t = Z.ZERO;
    while (!remaining.isZero()) {
      t = t.add(1).max(remaining.reciprocal().ceiling());
      add(t);
      remaining = remaining.subtract(new Q(1, t));
    }
  }
}
