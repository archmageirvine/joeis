package irvine.oeis.a335;

import irvine.oeis.Combiner;

/**
 * A335462 Number of (1,2,1) and (2,1,2)-matching permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335462 extends Combiner {

  /** Construct the sequence. */
  public A335462() {
    super(1, new Combiner(new A335446(), new A335453(), ADD), new A335460(), SUBTRACT);
  }
}
