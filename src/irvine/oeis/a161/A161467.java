package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A161467 Digital sum of n^3 is 3*(digital sum of n).
 * @author Gregory Morse
 */
public class A161467 extends FilterSequence {

  /** Construct the sequence. */
  public A161467() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n.pow(3)).equals(Functions.DIGIT_SUM.z(10, n).multiply(3)));
  }
}
