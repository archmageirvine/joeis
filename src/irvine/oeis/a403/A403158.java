package irvine.oeis.a403;

import irvine.oeis.FilterSequence;
import irvine.oeis.a217.A217511;

/**
 * A403158 Sizes of successive shells of the wurtzite / lonsdaleite crystal structure, centered on a cation.
 * @author Sean A. Irvine
 */
public class A403158 extends FilterSequence {

  /** Construct the sequence. */
  public A403158() {
    super(0, new A217511(), NONZERO);
  }
}
