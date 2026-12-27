package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A253108 Numbers k such that (sum of k^2 through (k+2)^2) + (k+1)^2 is prime.
 * @author Gregory Morse
 */
public class A253108 extends FilterSequence {

  /** Construct the sequence. */
  public A253108() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(3).multiply(4).add(n.square().multiply(14)).add(n.multiply(20)).add(11).isProbablePrime());
  }
}
