package irvine.oeis.a203;

import irvine.oeis.a020.A020985;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A203531 Run lengths in Golay-Rudin-Shapiro sequence A020985.
 * @author Gregory Morse
 */
public class A203531 extends RunLengthTransform {

  /** Construct the sequence. */
  public A203531() {
    super(0, new A020985());
  }
}
