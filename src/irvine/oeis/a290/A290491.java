package irvine.oeis.a290;

import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A290491 Number of ways to write 12*n+1 as x^2 + 4*y^2 + 8*z^4, where x and y are positive integers and z is a nonnegative integer.
 * @author Gregory Morse
 */
public class A290491 extends AffineSubsequence {

  /** Construct the sequence. */
  public A290491() {
    super(1, new SumRepresentationSequence(0,
      k -> k.add(1).square(),
      k -> k.add(1).square().multiply(4),
      k -> k.pow(4).multiply(8)), 12, 1);
  }
}
