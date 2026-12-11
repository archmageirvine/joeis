package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208968 Number of n-bead necklaces labeled with numbers -6..6 allowing reversal, with sum zero and first and second differences in -6..6.
 * @author Gregory Morse
 */
public class A208968 extends LambdaSequence {

  /** Construct the sequence. */
  public A208968() {
    super(1, new TripleNecklaces(6, Rule.SECOND, true)::count);
  }
}
