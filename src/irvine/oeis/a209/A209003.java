package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209003 Number of n-bead necklaces labeled with numbers -4..4 not allowing reversal, with sum zero and first and second differences in -4..4.
 * @author Gregory Morse
 */
public class A209003 extends LambdaSequence {

  /** Construct the sequence. */
  public A209003() {
    super(1, new TripleNecklaces(4, Rule.SECOND, false)::count);
  }
}
