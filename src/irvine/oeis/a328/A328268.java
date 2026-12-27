package irvine.oeis.a328;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328268 Total number of nodes in all walks on cubic lattice starting at (0,0,0), ending at (0,0,n), remaining in the first (nonnegative) octant and using steps which are permutations of (-2,1,2), (-1,0,2), (-1,1,1), (0,0,1).
 * @author Gregory Morse
 */
public class A328268 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328268() {
    super(0, new A328267(), (n, k) -> k.multiply(n + 1));
  }
}
