package irvine.oeis.a328;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328281 Total number of nodes in all n-step walks on cubic lattice starting at (0,0,0), ending at (0,floor(n/2),ceiling(n/2)), remaining in the first (nonnegative) octant and using steps (0,0,1), (0,1,0), (1,0,0), (-1,1,1), (1,-1,1), and (1,1,-1).
 * @author Gregory Morse
 */
public class A328281 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328281() {
    super(0, new A328280(), (n, k) -> k.multiply(n + 1));
  }
}
