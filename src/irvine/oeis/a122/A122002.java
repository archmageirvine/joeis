package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122002 a(0)=5; otherwise a(n) = (n mod 4) if n is odd, a(n) = h + 4, where h = (highest odd divisor of n) mod 4 if n is even.
 * @author Gregory Morse
 */
public class A122002 extends LambdaSequence {

  /** Construct the sequence. */
  public A122002() {
    super(0, n -> Z.valueOf(n == 0 ? 5 : (n & 1) == 1 ? n & 3 : 4 + ((n >> Long.numberOfTrailingZeros(n)) & 3)));
  }
}
