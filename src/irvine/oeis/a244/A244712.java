package irvine.oeis.a244;

import irvine.oeis.a124.A124343;
import irvine.oeis.transform.EulerTransform;

/**
 * A244712 Number of 2n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) n.
 * @author Gregory Morse
 */
public class A244712 extends EulerTransform {

  /** Construct the sequence. */
  public A244712() {
    super(0, new A124343().skip(), 0, 1);
  }
}
