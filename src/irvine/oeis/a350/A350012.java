package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A350012 Number of ways to write n as 4*x^4 + y^2 + (z^2 + 4^w)/2 with x,y,z,w nonnegative integers.
 * @author Gregory Morse
 */
public class A350012 extends AffineSubsequence {

  /** Construct the sequence. */
  public A350012() {
    super(1, new SumRepresentationSequence(0,
      k -> k.pow(4).multiply(8),
      k -> k.square().multiply2(),
      Z::square,
      k -> Z.FOUR.pow(k)), 2, 0);
  }
}
