package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333016 Smallest palindromic number &gt;= 2^n.
 * @author Gregory Morse
 */
public class A333016 extends LambdaSequence {

  /** Construct the sequence. */
  public A333016() {
    super(0, n -> Functions.NEXT_PALINDROME.z(Z.ONE.shiftLeft(n)));
  }
}
