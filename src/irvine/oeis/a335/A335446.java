package irvine.oeis.a335;

import irvine.oeis.Combiner;
import irvine.oeis.a008.A008480;

/**
 * A335446 Number of (1,2,1)-matching permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335446 extends Combiner {

  /** Construct the sequence. */
  public A335446() {
    super(1, new A008480(), new A335449(), SUBTRACT);
  }
}
