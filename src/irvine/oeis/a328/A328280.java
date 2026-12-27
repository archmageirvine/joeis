package irvine.oeis.a328;

import irvine.oeis.base.SymmetricOctantWalks;

/**
 * A328280 Number of n-step walks on cubic lattice starting at (0,0,0), ending at (0,floor(n/2),ceiling(n/2)), remaining in the first (nonnegative) octant and using steps (0,0,1), (0,1,0), (1,0,0), (-1,1,1), (1,-1,1), and (1,1,-1).
 * @author Gregory Morse
 */
public class A328280 extends SymmetricOctantWalks {

  /** Construct the sequence. */
  public A328280() {
    super(false, Projection.EDGE_BALANCED);
  }
}
