package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006995;

/**
 * A163170 Odd composite integers that are palindromes when written in binary.
 * @author Gregory Morse
 */
public class A163170 extends FilterSequence {

  /** Construct the sequence. */
  public A163170() {
    super(1, new A006995(), n -> n.compareTo(Z.ONE) > 0 && n.isOdd() && !n.isProbablePrime());
  }
}
