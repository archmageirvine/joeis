package irvine.oeis.a007;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A007446 Exponentiation of e.g.f. for primes.
 * @author Sean A. Irvine
 */
public class A007446 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A007446() {
    super(new A000040());
  }
}
