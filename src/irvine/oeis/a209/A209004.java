package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209004 Number of n-bead necklaces labeled with numbers -5..5 not allowing reversal, with sum zero and first and second differences in -5..5.
 * @author Gregory Morse
 */
public class A209004 extends LambdaSequence {

  /** Construct the sequence. */
  public A209004() {
    super(1, new TripleNecklaces(5, Rule.SECOND, false)::count);
  }
}
