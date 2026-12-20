package irvine.oeis.a034;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000040;

/**
 * A034902 a(i) is a square mod a(j), i &lt;&gt; j; a(n) prime; a(1) = 2.
 * @author Sean A. Irvine
 */
public class A034902 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034902() {
    super(1, new A000040(), (n, t) -> n.jacobi(t) == 1 && t.jacobi(n) == 1);
  }
}
