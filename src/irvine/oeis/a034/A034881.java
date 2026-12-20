package irvine.oeis.a034;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000027;

/**
 * A034881 a(1) = 1; for n&gt;1, a(n) = smallest integer &gt; a(n-1) such that a(n)*a(i)+1 is prime for all 1 &lt;= i &lt;= n-1.
 * @author Sean A. Irvine
 */
public class A034881 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034881() {
    super(1, new A000027(), (n, t) -> n.multiply(t).add(1).isProbablePrime());
  }
}
