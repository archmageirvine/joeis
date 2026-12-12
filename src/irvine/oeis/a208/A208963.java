package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208963 Number of n-bead necklaces labeled with numbers -1..1 allowing reversal, with sum zero and first and second differences in -1..1.
 * @author Gregory Morse
 */
public class A208963 extends LambdaSequence {

  /** Construct the sequence. */
  public A208963() {
    super(1, new TripleNecklaces(1, Rule.SECOND, true)::count);
  }
}
