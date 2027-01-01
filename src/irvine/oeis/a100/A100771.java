package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A100771 Distance from the nearest palindrome.
 * @author Gregory Morse
 */
public class A100771 extends LambdaSequence {

  /** Construct the sequence. */
  public A100771() {
    super(0, n -> Z.valueOf(n).subtract(Functions.PREV_PALINDROME.z(n)).min(Functions.NEXT_PALINDROME.z(n).subtract(n)));
  }
}
