package irvine.oeis.a253;

import irvine.oeis.a156.A156552;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A253551 Prime-shift array A246278 with A156552 applied to each entry.
 * @author Gregory Morse
 */
public class A253551 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A253551() {
    super(1, PrimeShiftStatistics.of(new A156552()));
  }
}
