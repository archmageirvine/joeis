package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A157929 Numbers k such that k^2+4, k^2+8, and k^2+10 are prime.
 * @author Gregory Morse
 */
public class A157929 extends FilterSequence {

  /** Construct the sequence. */
  public A157929() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().add(4).isProbablePrime() && n.square().add(8).isProbablePrime() && n.square()
        .add(10).isProbablePrime());
  }
}
