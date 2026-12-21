package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A330968 Prime numbers p such that 2*p - last digit of p is prime.
 * @author Gregory Morse
 */
public class A330968 extends FilterSequence {

  /** Construct the sequence. */
  public A330968() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.isProbablePrime() && n.multiply(2).subtract(n.mod(Z.valueOf(10))).isProbablePrime());
  }
}
