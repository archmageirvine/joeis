package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A118468 Numbers n for which the sum of the digits plus the sum of the digits of the square, equals the sum of the digits of the cube.
 * @author Gregory Morse
 */
public class A118468 extends FilterSequence {

  /** Construct the sequence. */
  public A118468() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).add(Functions.DIGIT_SUM.z(10, n
        .square())).equals(Functions.DIGIT_SUM.z(10, n.pow(3))));
  }
}
