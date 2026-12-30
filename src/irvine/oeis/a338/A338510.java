package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A338510 a(n) is smallest number in column n &gt;= 0 of the triangle in A247687.
 * @author Gregory Morse
 */
public class A338510 extends LambdaSequence {

  /** Construct the sequence. */
  public A338510() {
    super(0, n -> Functions.NEXT_PRIME.z(Z.ONE.shiftLeft(n + 1)).square().shiftLeft(n));
  }
}
