package irvine.oeis.a321;

import irvine.factor.factor.Jaguar;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A321876
 * @author Gregory Morse
 */
public class A321876 extends EulerProductArray {

  /** Construct the sequence. */
  public A321876() {
    super(0, (k, j, r) -> Jaguar.factor(j).sigma(k));
  }
}
