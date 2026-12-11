package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208962 Number of n-bead necklaces labeled with numbers -n..n allowing reversal, with sum zero and first and second differences in -n..n.
 * @author Gregory Morse
 */
public class A208962 extends LambdaSequence {

  /** Construct the sequence. */
  public A208962() {
    super(1, n -> new TripleNecklaces(Math.toIntExact(n), Rule.SECOND, true).count(n));
  }
}
