package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A126895 Numbers k such that (1365*k)^12 + 4094 is prime.
 * @author Gregory Morse
 */
public class A126895 extends FilterSequence {

  /** Construct the sequence. */
  public A126895() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> n.multiply(1365).pow(12).add(4094).isProbablePrime());
  }
}
