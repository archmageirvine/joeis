package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A257283 Numbers n not divisible by 3 such that n^2 written in base 3 has no digit &gt; 1.
 * @author Gregory Morse
 */
public class A257283 extends FilterSequence {

  /** Construct the sequence. */
  public A257283() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !n.mod(Z.THREE).isZero() && (Functions.DIGIT_MAX.z(3, n.square())
        .compareTo(Z.TWO) < 0));
  }
}
