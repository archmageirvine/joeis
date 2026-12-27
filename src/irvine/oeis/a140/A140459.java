package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A140459 A positive integer n is included if n can be added to d(n) in binary without any carries, where d(n) is the number of positive divisors of n. In other words, no 1 in the binary representation of n is in the same position as any 1 in the binary representation of d(n).
 * @author Gregory Morse
 */
public class A140459 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A140459() {
    super(1, 1, n -> (n & Functions.SIGMA0.l(n)) == 0);
  }
}
