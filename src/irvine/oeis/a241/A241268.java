package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A241268 Numbers n such that (n+1)^7-n^7 is not prime.
 * @author Gregory Morse
 */
public class A241268 extends FilterSequence {

  /** Construct the sequence. */
  public A241268() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.add(1).pow(7).subtract(n.pow(7)).isProbablePrime());
  }
}
