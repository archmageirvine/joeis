package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A135210 Numbers n such that Sum_digits(n) + Sum_digits(n+1) = Sum_digits(2*n+1).
 * @author Gregory Morse
 */
public class A135210 extends FilterSequence {

  /** Construct the sequence. */
  public A135210() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).add(Functions.DIGIT_SUM.z(10, n
        .add(1))).equals(Functions.DIGIT_SUM.z(10, n.multiply(2).add(1))));
  }
}
