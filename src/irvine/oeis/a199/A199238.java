package irvine.oeis.a199;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A199238 n mod (number of ones in binary representation of n).
 * @author Gregory Morse
 */
public class A199238 extends LambdaSequence {

  /** Construct the sequence. */
  public A199238() {
    super(1, n -> Z.valueOf(n % Long.bitCount(n)));
  }
}
