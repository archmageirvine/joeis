package irvine.oeis.a328;

import irvine.oeis.base.SymmetricOctantWalks;

/**
 * A328427 Number of 2n-step walks on cubic lattice starting at (0,0,0), ending at (n,y,z), remaining in the first (nonnegative) octant and using steps (0,0,1), (0,1,0), (1,0,0), (-1,1,1), (1,-1,1), and (1,1,-1).
 * @author Gregory Morse
 */
public class A328427 extends SymmetricOctantWalks {

  /** Construct the sequence. */
  public A328427() {
    super(false, Projection.MID_SLICE);
  }
}
