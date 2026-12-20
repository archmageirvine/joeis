package irvine.oeis.a023;

import irvine.oeis.a000.A000312;
import irvine.oeis.transform.EulerTransform;

/**
 * A023880 Number of partitions in expanding space.
 * @author Sean A. Irvine
 */
public class A023880 extends EulerTransform {

  /** Construct the sequence. */
  public A023880() {
    super(0, new A000312().skip(1), 1);
  }
}
