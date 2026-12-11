package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208964 Number of n-bead necklaces labeled with numbers -2..2 allowing reversal, with sum zero and first and second differences in -2..2.
 * @author Gregory Morse
 */
public class A208964 extends LambdaSequence {

  /** Construct the sequence. */
  public A208964() {
    super(1, new TripleNecklaces(2, Rule.SECOND, true)::count);
  }
}
