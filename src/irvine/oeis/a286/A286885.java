package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A286885 Number of ways to write 6*n+1 as x^2 + 3*y^2 + 54*z^2 with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A286885 extends AffineSubsequence {

  /** Construct the sequence. */
  public A286885() {
    super(0, new SumRepresentationSequence(0,
      Z::square,
      k -> k.square().multiply(3),
      k -> k.square().multiply(54)), 6, 1);
  }
}
