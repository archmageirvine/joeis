package irvine.oeis.a328;

import irvine.oeis.base.SymmetricOctantWalks;

/**
 * A328269 Number of walks on cubic lattice starting at (0,0,0), ending at (0,n,n), remaining in the first (nonnegative) octant and using steps (0,0,1), (0,1,0), (1,0,0), (-1,1,1), (1,-1,1), and (1,1,-1).
 * @author Gregory Morse
 */
public class A328269 extends SymmetricOctantWalks {

  /** Construct the sequence. */
  public A328269() {
    super(false, Projection.EDGE_MIDPOINT);
  }
}
