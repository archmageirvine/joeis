package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A261586 Odd numbers n such that the sum of the binary digits of n equals the sum of the binary digits of n^2.
 * @author Gregory Morse
 */
public class A261586 extends FilterSequence {

  /** Construct the sequence. */
  public A261586() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> Functions.DIGIT_SUM.z(2, n).equals(Functions.DIGIT_SUM.z(2, n.square())));
  }
}
