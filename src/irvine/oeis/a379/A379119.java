package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379119
 * @author Gregory Morse
 */
public class A379119 extends LambdaSequence {

  /** Construct the sequence. */
  public A379119() {
    super(1, n -> Z.valueOf(n).divide(A379113.largest(n)));
  }
}
