package irvine.oeis.a376;

import irvine.oeis.a078.A078147;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A376267 Run-lengths of first differences (A078147) of nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A376267 extends RunLengthTransform {

  /** Construct the sequence. */
  public A376267() {
    super(1, new A078147());
  }
}
