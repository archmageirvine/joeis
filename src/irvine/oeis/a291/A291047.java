package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A291047 Number of ways to write 4*n+1 as p^2 + q^2 + 8*r^2, where p is prime, and q and r are nonnegative integers.
 * @author Gregory Morse
 */
public class A291047 extends AffineSubsequence {

  /** Construct the sequence. */
  public A291047() {
    super(1, new SumRepresentationSequence(0,
      k -> Functions.PRIME.z(k.add(1)).square(),
      Z::square,
      k -> k.square().multiply(8)), 4, 1);
  }
}
