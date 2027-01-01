package irvine.oeis.a349;

import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A349956 Number of ways to write n as x^2 + 2*y^2 + (z^4 + 4*w^4)/5 with x,y,z,w nonnegative integers.
 * @author Gregory Morse
 */
public class A349956 extends AffineSubsequence {

  /** Construct the sequence. */
  public A349956() {
    super(0, new SumRepresentationSequence(0,
      k -> k.square().multiply(5),
      k -> k.square().multiply(10),
      k -> k.pow(4),
      k -> k.pow(4).multiply(4)), 5, 0);
  }
}
