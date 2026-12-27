package irvine.oeis.a281;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A281873 a(n+1) is the smallest number greater than a(n) such that Sum_{j=1..n+1} 1/a(j) &lt;= 4, a(1) = 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A281873 extends FiniteSequence {

  /** Construct the sequence. */
  public A281873() {
    super(1, FINITE, new Z[0]);
    Q remaining = new Q(4);
    Z d = Z.ZERO;
    while (!remaining.isZero()) {
      d = d.add(1).max(remaining.reciprocal().ceiling());
      add(d);
      remaining = remaining.subtract(new Q(1, d));
    }
  }
}
