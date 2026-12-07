package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a090.A090252;

/**
 * A354165 Nonprimes in A090252 in order of appearance.
 * @author Gregory Morse
 */
public class A354165 extends AbstractSequence {

  /** Construct the sequence. */
  public A354165() {
    super(1);
  }

  private final A090252 mA = new A090252();
  @Override
  public Z next() {
    Z value;
    do {
      value = mA.next();
    } while (mA.isPrimeTerm());
    return value;
  }
}
