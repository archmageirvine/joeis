package irvine.oeis.a025;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a001.A001477;

/**
 * A025043 a(n) is not of the form prime + a(k), k &lt; n.
 * @author Sean A. Irvine
 */
public class A025043 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A025043() {
    super(1, new A001477(), (n, t) -> !n.subtract(t).isProbablePrime());
  }
}
