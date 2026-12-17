package irvine.oeis.a075;

import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A075756 Number of hierarchies of hierarchies of hierarchies on n points.
 * @author Sean A. Irvine
 */
public class A075756 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A075756() {
    super(new A075744().skip());
  }
}
