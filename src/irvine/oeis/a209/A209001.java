package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209001 Number of n-bead necklaces labeled with numbers -2..2 not allowing reversal, with sum zero and first and second differences in -2..2.
 * @author Gregory Morse
 */
public class A209001 extends LambdaSequence {

  /** Construct the sequence. */
  public A209001() {
    super(1, new TripleNecklaces(2, Rule.SECOND, false)::count);
  }
}
