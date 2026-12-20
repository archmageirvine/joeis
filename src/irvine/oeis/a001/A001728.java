package irvine.oeis.a001;

import irvine.oeis.a000.A000813;
import irvine.oeis.gf.EgfSequence;

/**
 * A001728 Expansion of cos x / cos 4x.
 * @author Sean A. Irvine
 */
public class A001728 extends EgfSequence {

  /** Construct the sequence. */
  public A001728() {
    super(0, 2, new A000813().s());
  }
}
