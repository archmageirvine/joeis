package irvine.oeis.a279;

import irvine.oeis.a213.A213126;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A279059 Row sums of A213126.
 * @author Gregory Morse
 */
public class A279059 extends RowSumSequence {
  /** Construct the sequence. */
  public A279059() {
    super(0, new A213126());
  }
}
