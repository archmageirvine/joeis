package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260352 Numbers n such that both 2*n^2+11 and 2*(n+1)^2+11 are prime.
 * @author Gregory Morse
 */
public class A260352 extends FilterSequence {

  /** Construct the sequence. */
  public A260352() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.square().multiply(2).add(11).isProbablePrime() && n.add(1).square().multiply(2)
        .add(11).isProbablePrime());
  }
}
