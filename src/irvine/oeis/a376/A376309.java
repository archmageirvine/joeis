package irvine.oeis.a376;

import irvine.oeis.a057.A057820;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A376309 Run-lengths of the sequence of first differences of prime-powers.
 * @author Gregory Morse
 */
public class A376309 extends RunLengthTransform {

  /** Construct the sequence. */
  public A376309() {
    super(1, new A057820().skip());
  }
}
