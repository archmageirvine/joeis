package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A261832 Numbers n such that prime(n)^3 + n is prime.
 * @author Gregory Morse
 */
public class A261832 extends FilterSequence {

  /** Construct the sequence. */
  public A261832() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n).pow(3).add(n).isProbablePrime());
  }
}
