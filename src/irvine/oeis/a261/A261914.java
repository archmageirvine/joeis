package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261914 Largest palindrome &lt; n (or 0 if n=0).
 * @author Gregory Morse
 */
public class A261914 extends LambdaSequence {

  /** Construct the sequence. */
  public A261914() {
    super(0, n -> n == 0 ? Z.ZERO : Functions.PREV_PALINDROME.z(n - 1));
  }
}
