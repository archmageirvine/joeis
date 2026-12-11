package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208965 Number of n-bead necklaces labeled with numbers -3..3 allowing reversal, with sum zero and first and second differences in -3..3.
 * @author Gregory Morse
 */
public class A208965 extends LambdaSequence {

  /** Construct the sequence. */
  public A208965() {
    super(1, new TripleNecklaces(3, Rule.SECOND, true)::count);
  }
}
