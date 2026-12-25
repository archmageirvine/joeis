package irvine.oeis.a261;

import irvine.oeis.triangle.BoundedSubpermutationTriangle;

/**
 * A261763 Triangle read by rows: T(n,k) is the number of subpermutations of an n-set whose orbits are each of size at most k.
 * @author Gregory Morse
 */
public class A261763 extends BoundedSubpermutationTriangle {

  /** Construct the sequence. */
  public A261763() {
    super(true, false);
  }
}
