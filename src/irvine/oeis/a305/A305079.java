package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.LambdaSequence;

/**
 * A305079 Number of connected components of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A305079 extends LambdaSequence {

  /** Construct the sequence. */
  public A305079() {
    super(1, n -> Z.valueOf(HeinzComponents.components(n, 0).size()));
  }
}
