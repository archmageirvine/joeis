package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A154311 Numbers n such that sum of digits of n &gt; sum of digits of prime(n).
 * @author Gregory Morse
 */
public class A154311 extends FilterSequence {

  /** Construct the sequence. */
  public A154311() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).compareTo(Functions.DIGIT_SUM.z(10, Functions.PRIME.z(n))) > 0);
  }
}
