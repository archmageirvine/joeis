package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239115 Numbers n such that (n-1)*n^2-1 and n^2-(n-1) are both prime.
 * @author Gregory Morse
 */
public class A239115 extends FilterSequence {

  /** Construct the sequence. */
  public A239115() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(3).subtract(n.square()).subtract(1).isProbablePrime() && n.square().subtract(n)
        .add(1).isProbablePrime());
  }
}
