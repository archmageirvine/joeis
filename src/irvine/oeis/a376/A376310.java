package irvine.oeis.a376;

import irvine.oeis.a057.A057820;
import irvine.oeis.transform.SumOfRunsTransform;

/**
 * A376310 Run-sums of the sequence of first differences of prime-powers.
 * @author Gregory Morse
 */
public class A376310 extends SumOfRunsTransform {

  /** Construct the sequence. */
  public A376310() {
    super(1, new A057820().skip());
  }
}
