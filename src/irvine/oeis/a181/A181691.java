package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A181691 Numbers k such that Fibonacci(k) has exactly two 1's.
 * @author Gregory Morse
 */
public class A181691 extends FilterSequence {

  /** Construct the sequence. */
  public A181691() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(Functions.FIBONACCI.z(n).toString(10).chars().filter(_digit -> _digit == Character.forDigit(1, 10)).count()).equals(Z.valueOf(2)));
  }
}
