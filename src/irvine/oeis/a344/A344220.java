package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A344220 a(n) is the least k &gt;= 0 such that n XOR k is a binary palindrome (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A344220 extends LambdaSequence {

  /** Construct the sequence. */
  public A344220() {
    super(0, n -> Z.valueOf(n).xor(Functions.REVERSE.z(2, n)).and(Z.ONE.shiftLeft((Long.SIZE - Long.numberOfLeadingZeros(n)) / 2).subtract(1)));
  }
}
