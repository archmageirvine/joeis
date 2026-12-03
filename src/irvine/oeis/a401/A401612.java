package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A401612 allocated for Karan Sharma.
 * @author Gregory Morse
 */
public class A401612 extends LambdaSequence {

  /** Construct the sequence. */
  public A401612() {
    super(0, n -> Functions.PARTITIONS.z(125L * n + 99));
  }
}
