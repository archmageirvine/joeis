package irvine.oeis.a030;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a001.A001477;

/**
 * A030194 a(0)=0; a(n) is the smallest m such that m - a(i) is not a triangular number for any i &lt; n.
 * @author Sean A. Irvine
 */
public class A030194 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A030194() {
    super(0, new A001477(), (n, t) -> !n.subtract(t).shiftLeft(3).add(1).isSquare());
  }
}
