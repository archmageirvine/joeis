package irvine.oeis.a261;

import irvine.oeis.triangle.BoundedSubpermutationTriangle;

/**
 * A261762 Triangle read by rows: T(n,k) is the number of subpermutations of an n-set whose orbits are each of size at most k, and without fixed points. Equivalently, T(n,k) is the number of partial derangements of an n-set each of whose orbits is of size at most k.
 * @author Gregory Morse
 */
public class A261762 extends BoundedSubpermutationTriangle {

  /** Construct the sequence. */
  public A261762() {
    super(false, false);
  }
}
