package irvine.oeis.a138;

import irvine.oeis.a046.A046043;

/**
 * A138480 Autobiographical numbers: the first digit specifies how many 0's in the number, the next digit specifies how many 1's, etc. This version is not limited to 10 digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138480 extends A046043 {

  /** Construct the sequence. */
  public A138480() {
    // If r digits are nonzero, the r-1 nonzero counts beyond position 0 sum to r.
    // Thus digit values are among 0, 1, 2 and the zero count, so r <= 4 and length <= 9+4.
    super(13, false);
  }
}
