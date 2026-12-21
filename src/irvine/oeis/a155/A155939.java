package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A155939 Numbers k such that 13*k + 8 is not a prime.
 * @author Gregory Morse
 */
public class A155939 extends FilterSequence {

  /** Construct the sequence. */
  public A155939() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> !n.multiply(13).add(8).isProbablePrime());
  }
}
