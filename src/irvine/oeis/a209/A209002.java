package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209002 Number of n-bead necklaces labeled with numbers -3..3 not allowing reversal, with sum zero and first and second differences in -3..3.
 * @author Gregory Morse
 */
public class A209002 extends LambdaSequence {

  /** Construct the sequence. */
  public A209002() {
    super(1, new TripleNecklaces(3, Rule.SECOND, false)::count);
  }
}
