package irvine.oeis.a385;

import irvine.oeis.recur.PeriodicSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A385520 Expansion of Product_{k&gt;0} ((1 - q^(2*k))*(1 - q^(6*k))^3)/((1 - q^k)*(1 - q^(3*k))*(1 - q^(4*k))*(1 - q^(12*k))).
 * q^(12*k))).
 * @author Gregory Morse
 */
public class A385520 extends EulerTransform {

  /** Construct the sequence. */
  public A385520() {
    super(new PeriodicSequence(1, 0, 2, 1, 1, -2, 1, 1, 2, 0, 1, 0), 1);
  }
}
