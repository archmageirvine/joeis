package irvine.oeis.a208;

import irvine.math.group.SevenBeadNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208974 Number of 7-bead necklaces labeled with numbers -n..n allowing reversal, with sum zero and first and second differences in -n..n.
 * @author Gregory Morse
 */
public class A208974 extends LambdaSequence {

  /** Construct the sequence. */
  public A208974() {
    super(1, n -> SevenBeadNecklaces.count(Math.toIntExact(n), true));
  }
}
