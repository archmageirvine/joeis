package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A159780 Inner product of the binary representation of n and its reverse.
 * @author Gregory Morse
 */
public class A159780 extends LambdaSequence {

  /** Construct the sequence. */
  public A159780() {
    super(0, n -> Z.valueOf(Z.valueOf(n).and(Functions.REVERSE.z(2, n)).bitCount()));
  }
}
