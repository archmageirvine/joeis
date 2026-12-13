package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A354579 Number of distinct lengths of runs in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A354579 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A354579() {
    super(0, 0, p -> Z.valueOf(CompositionParts.distinct(CompositionParts.runLengths(p))));
  }
}
