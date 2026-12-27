package irvine.oeis.a328;

import irvine.oeis.base.SymmetricOctantWalks;

/**
 * A328299 Number of n-step walks on cubic lattice starting at (0,0,0), ending at (floor(n/3), floor((n+1)/3), floor((n+2)/3)), remaining in the first (nonnegative) octant and using steps (0,0,1), (0,1,0), (1,0,0), (-1,1,1), (1,-1,1), and (1,1,-1).
 * @author Gregory Morse
 */
public class A328299 extends SymmetricOctantWalks {

  /** Construct the sequence. */
  public A328299() {
    super(false, Projection.BALANCED);
  }
}
