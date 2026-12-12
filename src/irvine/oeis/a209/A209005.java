package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209005 Number of n-bead necklaces labeled with numbers -6..6 not allowing reversal, with sum zero and first and second differences in -6..6.
 * @author Gregory Morse
 */
public class A209005 extends LambdaSequence {

  /** Construct the sequence. */
  public A209005() {
    super(1, new TripleNecklaces(6, Rule.SECOND, false)::count);
  }
}
