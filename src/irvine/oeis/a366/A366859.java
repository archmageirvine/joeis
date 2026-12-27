package irvine.oeis.a366;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A366859 Antidiagonal sums of A366858.
 * @author Gregory Morse
 */
public class A366859 extends PrependSequence {

  /** Construct the sequence. */
  public A366859() {
    super(0, new RowSumSequence(1, new A366858()), 0);
  }
}
