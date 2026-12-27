package irvine.oeis.a328;

import irvine.oeis.base.SymmetricOctantWalks;

/**
 * A328267 Number of walks on cubic lattice starting at (0,0,0), ending at (0,0,n), remaining in the first (nonnegative) octant and using steps which are permutations of (-2,1,2), (-1,0,2), (-1,1,1), (0,0,1).
 * @author Gregory Morse
 */
public class A328267 extends SymmetricOctantWalks {

  /** Construct the sequence. */
  public A328267() {
    super(true, Projection.AXIS);
  }
}
