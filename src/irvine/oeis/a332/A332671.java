package irvine.oeis.a332;

import irvine.oeis.Combiner;
import irvine.oeis.a008.A008480;

/**
 * A332671 Number of non-unimodal permutations of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A332671 extends Combiner {

  /** Construct the sequence. */
  public A332671() {
    super(1, new A008480(), new A332288(), SUBTRACT);
  }
}
