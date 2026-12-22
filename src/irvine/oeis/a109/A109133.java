package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A109133 Numbers k such that (sum of digits)*(number of digits) + 1 is prime.
 * @author Gregory Morse
 */
public class A109133 extends FilterSequence {

  /** Construct the sequence. */
  public A109133() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).multiply(Math.max(1, Functions.DIGIT_LENGTH.i(10, n)))
        .add(1).isProbablePrime());
  }
}
