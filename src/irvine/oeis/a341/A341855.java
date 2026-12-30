package irvine.oeis.a341;

import irvine.oeis.a262.A262586;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A341855 Number of nonseparable trivalent maps with n nodes up to orientation preserving automorphisms.
 * @author Gregory Morse
 */
public class A341855 extends RowSumSequence {

  /** Construct the sequence. */
  public A341855() {
    super(3, new A262586());
  }
}
