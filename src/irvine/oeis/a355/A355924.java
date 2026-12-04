package irvine.oeis.a355;

import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A355924 Square array A(n,k) = A342671(A246278(n,k)), read by falling antidiagonals, where A342671(x) = gcd(sigma(x), A003961(x)).
 * gcd(sigma(x), A003961(x)).
 * @author Gregory Morse
 */
public class A355924 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A355924() {
    super(1, f -> f.sigma().gcd(PrimeShiftStatistics.nextShift(f)));
  }
}
