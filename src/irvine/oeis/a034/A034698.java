package irvine.oeis.a034;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000040;

/**
 * A034698 a(n) is the smallest prime such that a(1), ..., a(n-1) are squares mod a(n).
 * @author Sean A. Irvine
 */
public class A034698 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034698() {
    super(1, new A000040(), (n, t) -> t.jacobi(n) == 1);
  }
}
