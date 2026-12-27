package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227453 Numbers k such that the distance to the largest square less than k is a multiple of 4.
 * @author Gregory Morse
 */
public class A227453 extends FilterSequence {

  /** Construct the sequence. */
  public A227453() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (n.sqrt().square().compareTo(n) < 0) && n.subtract(n.sqrt().square())
        .mod(Z.FOUR).isZero());
  }
}
