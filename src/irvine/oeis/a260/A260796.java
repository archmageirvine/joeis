package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260796 Numbers k such that digit sum of prime(k) plus digit sum of prime(k+1) is prime.
 * @author Gregory Morse
 */
public class A260796 extends FilterSequence {

  /** Construct the sequence. */
  public A260796() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, Functions.PRIME.z(n)).add(Functions.DIGIT_SUM.z(10, Functions.PRIME.z(n
        .add(1)))).isProbablePrime());
  }
}
