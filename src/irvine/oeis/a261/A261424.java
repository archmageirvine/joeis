package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261424 Difference between n and the largest palindrome &lt;= n.
 * @author Gregory Morse
 */
public class A261424 extends LambdaSequence {

  /** Construct the sequence. */
  public A261424() {
    super(0, n -> Z.valueOf(n).subtract(Functions.PREV_PALINDROME.z(n)));
  }
}
