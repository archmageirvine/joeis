package irvine.oeis.a034;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a002.A002144;

/**
 * A034700 a(n) = smallest prime == 1 (mod 4) such that a(n) is a square mod a(i), all i&lt;n.
 * @author Sean A. Irvine
 */
public class A034700 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034700() {
    super(1, new A002144(), (n, t) -> t.jacobi(n) == 1);
  }
}
