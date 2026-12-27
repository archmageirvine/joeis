package irvine.oeis.a376;

import irvine.oeis.a078.A078147;
import irvine.oeis.transform.SumOfRunsTransform;

/**
 * A376264 Run-sums of first differences (A078147) of nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A376264 extends SumOfRunsTransform {

  /** Construct the sequence. */
  public A376264() {
    super(1, new A078147());
  }
}
