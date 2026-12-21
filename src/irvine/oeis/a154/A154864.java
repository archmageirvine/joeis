package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A154864 Nonprimes k such that the largest digit of prime(k) is even.
 * @author Gregory Morse
 */
public class A154864 extends FilterSequence {

  /** Construct the sequence. */
  public A154864() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.isProbablePrime()) && Functions.DIGIT_MAX.z(10, Functions.PRIME.z(n)).isEven());
  }
}
