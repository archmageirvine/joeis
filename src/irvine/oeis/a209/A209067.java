package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209067 Number of n-bead necklaces labeled with numbers -2..2 not allowing reversal, with sum zero and avoiding the pattern z z+1 z+2.
 * @author Gregory Morse
 */
public class A209067 extends LambdaSequence {

  /** Construct the sequence. */
  public A209067() {
    super(1, new TripleNecklaces(2, Rule.NO_RISE, false)::count);
  }
}
