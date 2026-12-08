package irvine.oeis.a323;

import irvine.oeis.a306.A306211;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A323826 RUNS transform of A306211.
 * @author Gregory Morse
 */
public class A323826 extends RunLengthTransform {

  /** Construct the sequence. */
  public A323826() {
    super(new A306211());
  }
}
