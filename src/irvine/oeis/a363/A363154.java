package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a173.A173018;
import irvine.oeis.a349.A349203;

/**
 * A363154 Triangle read by rows. The Hadamard product of A173018 and A349203.
 * @author Gregory Morse
 */
public class A363154 extends Sequence0 {

  private final A173018 mA = new A173018();
  private final A349203 mB = new A349203();

  @Override
  public Z next() {
    return mA.next().multiply(mB.next());
  }
}
