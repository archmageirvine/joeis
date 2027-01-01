package irvine.oeis.a290;

import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A290472 Number of ways to write 6*n+1 as x^2 + 3*y^2 + 7*z^2, where x is a positive integer, and y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A290472 extends AffineSubsequence {

  /** Construct the sequence. */
  public A290472() {
    super(0, new SumRepresentationSequence(0,
      k -> k.add(1).square(),
      k -> k.square().multiply(3),
      k -> k.square().multiply(7)), 6, 1);
  }
}
