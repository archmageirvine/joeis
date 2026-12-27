package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A300473 Numbers k with the property that k^2 + 21k + 1 is prime.
 * @author Gregory Morse
 */
public class A300473 extends FilterSequence {

  /** Construct the sequence. */
  public A300473() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(n.multiply(21)).add(1).isProbablePrime());
  }
}
