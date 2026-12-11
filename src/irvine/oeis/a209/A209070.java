package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209070 Number of n-bead necklaces labeled with numbers -5..5 not allowing reversal, with sum zero and avoiding the pattern z z+1 z+2.
 * @author Gregory Morse
 */
public class A209070 extends LambdaSequence {

  /** Construct the sequence. */
  public A209070() {
    super(1, new TripleNecklaces(5, Rule.NO_RISE, false)::count);
  }
}
