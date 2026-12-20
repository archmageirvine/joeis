package irvine.oeis.a002;

import irvine.oeis.recur.PeriodicSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A002655 Expansion of Product_{i &gt;= 1} (1 - q^i)*(1 - q^(7*i)).
 * @author Sean A. Irvine
 */
public class A002655 extends EulerTransform {

  /** Construct the sequence. */
  public A002655() {
    super(0, new PeriodicSequence(-1, -1, -1, -1, -1, -1, -2), 1);
  }
}
