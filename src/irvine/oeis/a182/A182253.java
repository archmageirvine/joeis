package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A182253 Nonprime numbers n such that n^2 + n + 1 is prime.
 * @author Gregory Morse
 */
public class A182253 extends FilterSequence {

  /** Construct the sequence. */
  public A182253() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> (!n.isProbablePrime()) && n.square().add(n).add(1).isProbablePrime());
  }
}
