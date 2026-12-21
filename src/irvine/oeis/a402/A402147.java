package irvine.oeis.a402;

import irvine.oeis.Combiner;
import irvine.oeis.a008.A008480;

/**
 * A402147 Number of 1-based non-restricted growth permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A402147 extends Combiner {

  /** Construct the sequence. */
  public A402147() {
    super(1, new A008480(), new A402146(), SUBTRACT);
  }
}
