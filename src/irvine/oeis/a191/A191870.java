package irvine.oeis.a191;

import irvine.oeis.a156.A156528;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A191870 Row sums of A156528.
 * @author Gregory Morse
 */
public class A191870 extends RowSumSequence {
  /** Construct the sequence. */
  public A191870() {
    super(0, new A156528());
  }
}
