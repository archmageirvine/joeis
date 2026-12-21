package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A174392 Neither n-1 nor n+1 is prime.
 * @author Gregory Morse
 */
public class A174392 extends FilterSequence {

  /** Construct the sequence. */
  public A174392() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> (!n.subtract(1).isProbablePrime()) && (!n.add(1).isProbablePrime()));
  }
}
