package irvine.oeis.a025;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a001.A001477;

/**
 * A025044 a(n) not of form prime - a(k), k &lt; n.
 * @author Sean A. Irvine
 */
public class A025044 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A025044() {
    super(1, new A001477(), (n, t) -> !n.add(t).isProbablePrime());
  }
}
