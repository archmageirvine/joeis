package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A321533 Numbers k such that sigma(k) = sigma(k+19), where sigma(k) is the sum of the divisors of k.
 * @author Gregory Morse
 */
public class A321533 extends FilterSequence {

  /** Construct the sequence. */
  public A321533() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).equals(Functions.SIGMA.z(1, n.add(19))));
  }
}
