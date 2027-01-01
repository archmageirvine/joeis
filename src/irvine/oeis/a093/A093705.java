package irvine.oeis.a093;

import irvine.oeis.FilterPositionSequence;

/**
 * A093705 Numbers that are divisible by the total number of 1's in the binary expansions of all their divisors.
 * @author Gregory Morse
 */
public class A093705 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A093705() {
    super(1, 1, new A093653(), (k, n) -> k % n.longValueExact() == 0);
  }
}
