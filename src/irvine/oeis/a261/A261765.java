package irvine.oeis.a261;

import irvine.oeis.triangle.BoundedSubpermutationTriangle;

/**
 * A261765 Triangle read by rows: T(n,k) is the number of subpermutations of an n-set, whose orbits are each of size at most k with at least one orbit of size exactly k, and without fixed points. Equivalently, T(n,k) is the number of partial derangements of an n-set each of whose orbits is of size at most k with at least one orbit of size exactly k, and without fixed points.
 * @author Gregory Morse
 */
public class A261765 extends BoundedSubpermutationTriangle {

  /** Construct the sequence. */
  public A261765() {
    super(false, true);
  }
}
