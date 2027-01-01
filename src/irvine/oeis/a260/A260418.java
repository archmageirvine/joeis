package irvine.oeis.a260;

import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A260418 Number of ways to write 12*n+5 as 4*x^4 + 4*y^2 + z^2, where x is a nonnegative integer, and y and z are positive integers.
 * @author Gregory Morse
 */
public class A260418 extends AffineSubsequence {

  /** Construct the sequence. */
  public A260418() {
    super(0, new SumRepresentationSequence(0,
      k -> k.pow(4).multiply(4),
      k -> k.add(1).square().multiply(4),
      k -> k.add(1).square()), 12, 5);
  }
}
