package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208967 Number of n-bead necklaces labeled with numbers -5..5 allowing reversal, with sum zero and first and second differences in -5..5.
 * @author Gregory Morse
 */
public class A208967 extends LambdaSequence {

  /** Construct the sequence. */
  public A208967() {
    super(1, new TripleNecklaces(5, Rule.SECOND, true)::count);
  }
}
