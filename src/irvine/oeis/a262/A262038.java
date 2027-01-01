package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A262038 Least palindrome &gt;= n.
 * @author Gregory Morse
 */
public class A262038 extends LambdaSequence {

  /** Construct the sequence. */
  public A262038() {
    super(0, n -> Functions.NEXT_PALINDROME.z(n));
  }
}
