package irvine.oeis.a066;

import irvine.oeis.a096.A096332;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A066537 Number of planar graphs on n labeled nodes.
 * @author Sean A. Irvine
 */
public class A066537 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A066537() {
    super(new A096332());
  }
}
