package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A115420 Numbers having a 1 in position 4 of their binary expansion.
 * @author Gregory Morse
 */
public class A115420 extends LambdaSequence {

  /** Construct the sequence. */
  public A115420() {
    super(1, n ->
      Z.valueOf(n).add(15).add(Z.valueOf(n).subtract(1).divide(Z.valueOf(16)).multiply(16)));
  }
}
