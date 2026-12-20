package irvine.oeis.a014;

import irvine.oeis.transform.EulerTransform;

/**
 * A014595 Conjectured dimensions of spaces of weight systems of chord diagrams.
 * @author Sean A. Irvine
 */
public class A014595 extends EulerTransform {

  /** Construct the sequence. */
  public A014595() {
    super(0, new A014605().skip(), 1L);
  }
}
