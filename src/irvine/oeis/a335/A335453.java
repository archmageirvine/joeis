package irvine.oeis.a335;

import irvine.oeis.Combiner;
import irvine.oeis.a008.A008480;

/**
 * A335453 Number of (2,1,2)-matching permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335453 extends Combiner {

  /** Construct the sequence. */
  public A335453() {
    super(1, new A008480(), new A335450(), SUBTRACT);
  }
}
