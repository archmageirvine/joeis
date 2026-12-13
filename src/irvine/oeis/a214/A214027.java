package irvine.oeis.a214;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214027 The number of zeros in the fundamental Pisano period of the sequence A000129 mod n.
 * @author Gregory Morse
 */
public class A214027 extends LambdaSequence {

  /** Construct the sequence. */
  public A214027() {
    super(1, n -> QuadraticFibonacci.zeros(2, Z.valueOf(n)));
  }
}
