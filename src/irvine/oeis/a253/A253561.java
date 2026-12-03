package irvine.oeis.a253;

import irvine.oeis.a122.A122111;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A253561 Square array read by antidiagonals: A(row,col) = A122111(A246278(row,col)).
 * @author Gregory Morse
 */
public class A253561 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A253561() {
    super(2, PrimeShiftStatistics.of(new A122111()));
  }
}
