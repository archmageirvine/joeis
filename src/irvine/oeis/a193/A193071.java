package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A193071 Odd numbers N for which sigma(N^2) is not prime.
 * @author Gregory Morse
 */
public class A193071 extends FilterSequence {

  /** Construct the sequence. */
  public A193071() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> !Functions.SIGMA.z(1, n.square()).isProbablePrime());
  }
}
