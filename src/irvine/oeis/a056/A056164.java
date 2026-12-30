package irvine.oeis.a056;

import irvine.oeis.DifferenceSequence;

/**
 * A056164 Number of ordered antichain covers of an unlabeled n-set; labeled T_1-hypergraphs (without empty hyperedges) with n hyperedges.
 * @author Gregory Morse
 */
public class A056164 extends DifferenceSequence {

  /** Construct the sequence. */
  public A056164() {
    super(1, new A056163());
  }
}
