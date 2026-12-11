package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209006 Number of n-bead necklaces labeled with numbers -7..7 not allowing reversal, with sum zero and first and second differences in -7..7.
 * @author Gregory Morse
 */
public class A209006 extends LambdaSequence {

  /** Construct the sequence. */
  public A209006() {
    super(1, new TripleNecklaces(7, Rule.SECOND, false)::count);
  }
}
