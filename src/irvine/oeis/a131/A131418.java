package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A131418 Numbers n such that Sum_digits(n)=Sum_digits[n+Sum_digits(n)], with n&gt;=0.
 * @author Gregory Morse
 */
public class A131418 extends FilterSequence {

  /** Construct the sequence. */
  public A131418() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).equals(Functions.DIGIT_SUM.z(10, n.add(Functions.DIGIT_SUM.z(10, n)))));
  }
}
