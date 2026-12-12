package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208966 Number of n-bead necklaces labeled with numbers -4..4 allowing reversal, with sum zero and first and second differences in -4..4.
 * @author Gregory Morse
 */
public class A208966 extends LambdaSequence {

  /** Construct the sequence. */
  public A208966() {
    super(1, new TripleNecklaces(4, Rule.SECOND, true)::count);
  }
}
