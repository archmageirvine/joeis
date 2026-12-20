package irvine.oeis.a034;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000040;

/**
 * A034900 a(n) is square mod a(i), i &lt; n; a(n) prime; a(1) = 2.
 * @author Sean A. Irvine
 */
public class A034900 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034900() {
    super(1, new A000040(), (n, t) -> n.jacobi(t) == 1);
  }
}
