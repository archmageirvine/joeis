package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209000 Number of n-bead necklaces labeled with numbers -1..1 not allowing reversal, with sum zero and first and second differences in -1..1.
 * @author Gregory Morse
 */
public class A209000 extends LambdaSequence {

  /** Construct the sequence. */
  public A209000() {
    super(1, new TripleNecklaces(1, Rule.SECOND, false)::count);
  }
}
