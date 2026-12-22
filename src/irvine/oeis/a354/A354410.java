package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A354410 Numbers with as many zeros as the sum of their digits.
 * @author Gregory Morse
 */
public class A354410 extends FilterSequence {

  /** Construct the sequence. */
  public A354410() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(10).chars().filter(_digit -> _digit == Character.forDigit(0,
        10)).count()).equals(Functions.DIGIT_SUM.z(10, n)));
  }
}
