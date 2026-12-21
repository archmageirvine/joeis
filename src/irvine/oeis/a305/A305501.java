package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.LambdaSequence;

/**
 * A305501 Number of connected components of the integer partition y + 1 where y is the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A305501 extends LambdaSequence {

  /** Construct the sequence. */
  public A305501() {
    super(1, n -> Z.valueOf(HeinzComponents.components(n, 1).size()));
  }
}
