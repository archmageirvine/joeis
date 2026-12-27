package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A225098 Numbers k such that k^2 - 2 and 2*k^2 - 1 are both prime.
 * @author Gregory Morse
 */
public class A225098 extends FilterSequence {

  /** Construct the sequence. */
  public A225098() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().subtract(2).isProbablePrime() && n.square().multiply(2).subtract(1).isProbablePrime());
  }
}
