package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208969 Number of n-bead necklaces labeled with numbers -7..7 allowing reversal, with sum zero and first and second differences in -7..7.
 * @author Gregory Morse
 */
public class A208969 extends LambdaSequence {

  /** Construct the sequence. */
  public A208969() {
    super(1, new TripleNecklaces(7, Rule.SECOND, true)::count);
  }
}
