package irvine.oeis.a328;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328270 Total number of nodes in all walks on cubic lattice starting at (0,0,0), ending at (0,n,n), remaining in the first (nonnegative) octant and using steps (0,0,1), (0,1,0), (1,0,0), (-1,1,1), (1,-1,1), and (1,1,-1).
 * @author Gregory Morse
 */
public class A328270 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328270() {
    super(0, new A328269(), (n, k) -> k.multiply(2L * n + 1));
  }
}
