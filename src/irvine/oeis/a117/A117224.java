package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A117224 Numbers for which the square and the cube have the same digital sum.
 * @author Gregory Morse
 */
public class A117224 extends FilterSequence {

  /** Construct the sequence. */
  public A117224() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n.square()).equals(Functions.DIGIT_SUM.z(10, n.pow(3))));
  }
}
