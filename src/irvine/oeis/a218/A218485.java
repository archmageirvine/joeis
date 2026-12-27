package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A218485 Positive numbers differing from next greater square by a square.
 * @author Gregory Morse
 */
public class A218485 extends FilterSequence {

  /** Construct the sequence. */
  public A218485() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.sqrt().add(1).square().subtract(n).isSquare());
  }
}
