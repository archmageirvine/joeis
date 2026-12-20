package irvine.oeis.a004;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A004024 Theta series of b.c.c. lattice with respect to deep hole.
 * @author Sean A. Irvine
 */
public class A004024 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A004024() {
    super(0, "4*A045831(x)");
  }
}
