package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A261423 Largest palindrome &lt;= n.
 * @author Gregory Morse
 */
public class A261423 extends LambdaSequence {

  /** Construct the sequence. */
  public A261423() {
    super(0, n -> Functions.PREV_PALINDROME.z(n));
  }
}
