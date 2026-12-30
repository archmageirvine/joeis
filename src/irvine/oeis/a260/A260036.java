package irvine.oeis.a260;

import irvine.oeis.a033.A033511;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A260036 Number of configurations of the general monomer-dimer model for an 8 X 2n square lattice.
 * @author Gregory Morse
 */
public class A260036 extends AffineSubsequence {

  /** Construct the sequence. */
  public A260036() {
    super(0, new A033511(), 2, 0);
  }
}
