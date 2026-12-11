package irvine.oeis.a209;

import irvine.math.group.SevenBeadNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209011 Number of 7-bead necklaces labeled with numbers -n..n not allowing reversal, with sum zero and first and second differences in -n..n.
 * @author Gregory Morse
 */
public class A209011 extends LambdaSequence {

  /** Construct the sequence. */
  public A209011() {
    super(1, n -> SevenBeadNecklaces.count(Math.toIntExact(n), false));
  }
}
