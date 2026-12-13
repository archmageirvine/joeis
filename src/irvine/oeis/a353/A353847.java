package irvine.oeis.a353;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A353847 Composition run-sum transformation in terms of standard composition numbers. The a(k)-th composition in standard order is the sequence of run-sums of the k-th composition in standard order. Takes each index of a row of A066099 to the index of the row consisting of its run-sums.
 * @author Gregory Morse
 */
public class A353847 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A353847() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runSums(p)));
  }
}
