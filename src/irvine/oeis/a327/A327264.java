package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A327264 Numbers k with digit_sum(2*k) = digit_sum(2+k).
 * @author Gregory Morse
 */
public class A327264 extends FilterSequence {

  /** Construct the sequence. */
  public A327264() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n.multiply(2)).equals(Functions.DIGIT_SUM.z(10, n.add(2))));
  }
}
