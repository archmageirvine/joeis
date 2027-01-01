package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334045 Bitwise NOR of binary representation of n and n-1.
 * @author Gregory Morse
 */
public class A334045 extends LambdaSequence {

  /** Construct the sequence. */
  public A334045() {
    super(1, n -> Z.valueOf((Long.highestOneBit(n) - 1) & ~(n | (n - 1))));
  }
}
