package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309932 Distance from n to closest palindrome that is different from n.
 * @author Gregory Morse
 */
public class A309932 extends LambdaSequence {

  /** Construct the sequence. */
  public A309932() {
    super(0, n -> n == 0 ? Z.ONE : Z.valueOf(n).subtract(Functions.PREV_PALINDROME.z(n - 1)).min(Functions.NEXT_PALINDROME.z(n + 1).subtract(n)));
  }
}
