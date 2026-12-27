package irvine.oeis.a328;

import irvine.oeis.base.SymmetricOctantWalks;

/**
 * A328300 Number T(n,k) of n-step walks on cubic lattice starting at (0,0,0), ending at (0,k,n-k), remaining in the first (nonnegative) octant and using steps (0,0,1), (0,1,0), (1,0,0), (-1,1,1), (1,-1,1), and (1,1,-1); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A328300 extends SymmetricOctantWalks {

  /** Construct the sequence. */
  public A328300() {
    super(false, Projection.EDGE);
  }
}
