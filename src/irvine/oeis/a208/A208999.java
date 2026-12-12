package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208999 Number of n-bead necklaces labeled with numbers -n..n not allowing reversal, with sum zero and first and second differences in -n..n.
 * @author Gregory Morse
 */
public class A208999 extends LambdaSequence {

  /** Construct the sequence. */
  public A208999() {
    super(1, n -> new TripleNecklaces(Math.toIntExact(n), Rule.SECOND, false).count(n));
  }
}
