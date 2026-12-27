package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a027.A027750;

/**
 * A182469 Triangle read by rows in which row n lists the odd divisors of n.
 * @author Gregory Morse
 */
public class A182469 extends FilterSequence {

  /** Construct the sequence. */
  public A182469() {
    super(1, new A027750(), Z::isOdd);
  }
}
