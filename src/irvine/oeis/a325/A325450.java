package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A325450 Numbers k such that sum of digits (k) and sum of digits (k^2) is 9.
 * @author Gregory Morse
 */
public class A325450 extends FilterSequence {

  /** Construct the sequence. */
  public A325450() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).equals(Z.valueOf(9)) && Functions.DIGIT_SUM.z(10, n
        .pow(2)).equals(Z.valueOf(9)));
  }
}
