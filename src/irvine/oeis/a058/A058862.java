package irvine.oeis.a058;

import irvine.oeis.a007.A007134;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A058862 Number of chordal labeled graphs (connected or not) with n nodes.
 * @author Sean A. Irvine
 */
public class A058862 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A058862() {
    super(new A007134());
    setOffset(1);
    super.next();
  }
}
