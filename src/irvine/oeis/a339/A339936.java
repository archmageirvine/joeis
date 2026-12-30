package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.PowerfulPartSequence;
import irvine.oeis.a356.A356871;

/**
 * A339936 Odd coreful abundant numbers: the odd terms of A308053.
 * @author Gregory Morse
 */
public class A339936 extends PowerfulPartSequence {

  /** Construct the sequence. */
  public A339936() {
    super(1, new FilterSequence(1, new A356871(), n -> n.testBit(0)));
  }

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (n.isEven());
    return n;
  }
}
