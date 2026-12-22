package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A129631 Numbers k such that sum of digits of binomial(k+1, k-1) is a prime.
 * @author Gregory Morse
 */
public class A129631 extends FilterSequence {

  /** Construct the sequence. */
  public A129631() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, Functions.BINOMIAL.z(n.add(1), n.subtract(1))).isProbablePrime());
  }
}
