package irvine.oeis.a350;

import irvine.oeis.Combiner;
import irvine.oeis.a008.A008480;
import irvine.oeis.a345.A345164;

/**
 * A350251 Number of non-alternating permutations of the multiset of prime factors of n.
 * @author Gregory Morse
 */
public class A350251 extends Combiner {

  /** Construct the sequence. */
  public A350251() {
    super(1, new A008480(), new A345164(), SUBTRACT);
  }
}
