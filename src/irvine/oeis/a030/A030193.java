package irvine.oeis.a030;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a001.A001477;

/**
 * A030193 Let S = squares; a(0)=0; a(n) = smallest m such that m - a(i) is not in S for any i &lt; n.
 * @author Sean A. Irvine
 */
public class A030193 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A030193() {
    super(0, new A001477(), (n, t) -> !n.subtract(t).isSquare());
  }
}
