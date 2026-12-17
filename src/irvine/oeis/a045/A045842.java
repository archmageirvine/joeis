package irvine.oeis.a045;

import irvine.oeis.a001.A001156;
import irvine.oeis.transform.EulerTransform;

/**
 * A045842 Expansion of Product_{k&gt;=0} 1/(1 - x^(k+1))^A001156(k).
 * @author Sean A. Irvine
 */
public class A045842 extends EulerTransform {

  /** Construct the sequence. */
  public A045842() {
    super(0, new A001156(), 1);
  }
}
