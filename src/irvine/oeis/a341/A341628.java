package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A341628 Square array A(n,k) = A006530(A341527(A246278(n,k))), read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A341628 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A341628() {
    super(1, PrimeShiftStatistics.of(new A341527(), Functions.GPF::z));
  }
}
