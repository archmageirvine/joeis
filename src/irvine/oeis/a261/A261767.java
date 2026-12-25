package irvine.oeis.a261;

import irvine.oeis.triangle.BoundedSubpermutationTriangle;

/**
 * A261767 Triangle read by rows: T(n,k) is the number of subpermutations of an n-set, whose orbits are each of size at most k with at least one orbit of size exactly k.
 * @author Gregory Morse
 */
public class A261767 extends BoundedSubpermutationTriangle {

  /** Construct the sequence. */
  public A261767() {
    super(true, true);
  }
}
