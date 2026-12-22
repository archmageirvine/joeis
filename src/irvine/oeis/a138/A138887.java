package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A138887 Numbers that are not Sophie Germain primes.
 * @author Gregory Morse
 */
public class A138887 extends FilterSequence {

  /** Construct the sequence. */
  public A138887() {
    super(0, new LambdaSequence(0, Z::valueOf), n -> (!n.isProbablePrime()) || (!n.multiply(2).add(1).isProbablePrime()));
  }
}
