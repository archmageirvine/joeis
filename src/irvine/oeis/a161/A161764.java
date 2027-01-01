package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161764 a(n) is the largest multiple of {the number of 1's in the binary representation of n} that is &lt;= n.
 * @author Gregory Morse
 */
public class A161764 extends LambdaSequence {

  /** Construct the sequence. */
  public A161764() {
    super(1, n -> Z.valueOf(n - n % Long.bitCount(n)));
  }
}
