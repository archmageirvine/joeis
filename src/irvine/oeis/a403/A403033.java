package irvine.oeis.a403;

import irvine.oeis.Combiner;
import irvine.oeis.a319.A319410;

/**
 * A403033 a(n) = excess of the number of vertices of the convex hull of the points (x,y) with 1 &lt;= x,y &lt;= n-1 and x*y == 1 (mod n) over the lower bound 2*(tau(n-1) - 1), where tau = A000005.
 * @author Sean A. Irvine
 */
public class A403033 extends Combiner {

  /** Construct the sequence. */
  public A403033() {
    super(2, new A403031(), new A319410().skip(), SUBTRACT);
  }
}
