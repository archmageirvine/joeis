package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A193066 Odd numbers N such that numerator(sigma(N^2)/N^2) is a prime.
 * @author Gregory Morse
 */
public class A193066 extends FilterSequence {

  /** Construct the sequence. */
  public A193066() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> new Q(Functions.SIGMA.z(1, n.square()), n.square()).num().isProbablePrime());
  }
}
