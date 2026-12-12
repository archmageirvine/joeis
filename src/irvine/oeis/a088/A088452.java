package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088452
 * @author Gregory Morse
 */
public class A088452 extends LambdaSequence {

  /** Construct the sequence. */
  public A088452() {
    super(1, n -> Z.valueOf(A088443.eliminationOrder(Math.toIntExact(n), 4)[Math.toIntExact(n) - 1]));
  }
}
