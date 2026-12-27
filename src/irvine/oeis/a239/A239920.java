package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239920 Integers n such that 2n^2+1, 2n^3+1 and 2n^4+1 are prime.
 * @author Gregory Morse
 */
public class A239920 extends FilterSequence {

  /** Construct the sequence. */
  public A239920() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.square().multiply(2).add(1).isProbablePrime() && n.pow(3).multiply(2).add(1).isProbablePrime() && n
        .pow(4).multiply(2).add(1).isProbablePrime());
  }
}
