package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A224694 Numbers n such that n^2 AND n = 0, where AND is the bitwise logical AND operator.
 * @author Gregory Morse
 */
public class A224694 extends FilterSequence {

  /** Construct the sequence. */
  public A224694() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> n.pow(2).and(n).equals(Z.valueOf(0)));
  }
}
