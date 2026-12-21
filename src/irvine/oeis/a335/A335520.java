package irvine.oeis.a335;

import irvine.oeis.Combiner;
import irvine.oeis.a008.A008480;

/**
 * A335520 Number of (1,2,3)-matching permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335520 extends Combiner {

  /** Construct the sequence. */
  public A335520() {
    super(1, new A008480(), new A335521(), SUBTRACT);
  }
}
