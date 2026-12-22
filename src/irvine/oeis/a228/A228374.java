package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A228374 Numbers k such that 2*prime(k) - prime(k+1) is not prime.
 * @author Gregory Morse
 */
public class A228374 extends FilterSequence {

  /** Construct the sequence. */
  public A228374() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !Functions.PRIME.z(n).multiply(2).subtract(Functions.PRIME.z(n.add(1))).isProbablePrime());
  }
}
