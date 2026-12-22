package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A243615 Numbers n whose digital sum equals the number of binary digits in its binary expansion.
 * @author Gregory Morse
 */
public class A243615 extends FilterSequence {

  /** Construct the sequence. */
  public A243615() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).equals(Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(2, n)))));
  }
}
