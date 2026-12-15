package irvine.oeis.a321;

import irvine.factor.factor.Jaguar;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A321877
 * @author Gregory Morse
 */
public class A321877 extends EulerProductArray {

  /** Construct the sequence. */
  public A321877() {
    super(0, (k, j, r) -> Jaguar.factor(j).sigma(k).multiply((r & 1) == 0 ? -1 : 1));
  }
}
