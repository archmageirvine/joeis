package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A182438 Numbers n such that neither n^2+n-1 nor n^2-n-1 is prime.
 * @author Gregory Morse
 */
public class A182438 extends FilterSequence {

  /** Construct the sequence. */
  public A182438() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.square().add(n).subtract(1).isProbablePrime()) && (!n.square().subtract(n)
        .subtract(1).isProbablePrime()));
  }
}
