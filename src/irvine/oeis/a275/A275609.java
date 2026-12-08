package irvine.oeis.a275;

import irvine.oeis.GreedySquareSpiral;

/**
 * A275609 Square spiral in which each new term is the least nonnegative integer distinct from its (already assigned) eight neighbors.
 * assigned) eight neighbors.
 * @author Gregory Morse
 */
public class A275609 extends GreedySquareSpiral {

  /** Construct the sequence. */
  public A275609() {
    super(0, 0, Rule.KING);
  }
}
