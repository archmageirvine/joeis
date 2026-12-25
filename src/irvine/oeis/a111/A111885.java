package irvine.oeis.a111;

import irvine.oeis.a112.A112492;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A111885 Row sums of triangle A112492.
 * @author Gregory Morse
 */
public class A111885 extends RowSumSequence {

  /** Construct the sequence. */
  public A111885() {
    super(0, new A112492());
  }
}
