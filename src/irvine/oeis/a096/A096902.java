package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096902 Numbers n such that 3*prime(n) + 2*prime(n+1) is prime.
 * @author Gregory Morse
 */
public class A096902 extends FilterSequence {

  /** Construct the sequence. */
  public A096902() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(3).add(Functions.PRIME.z(n.add(1)).multiply(2)).isProbablePrime());
  }
}
