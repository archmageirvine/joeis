package irvine.oeis.a003;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.math.z.Z;

/**
 * A003646 Class number of binary quadratic forms with fundamental discriminant A003658(n),n&gt;=2.
 * @author Gregory Morse
 */
public class A003646 extends A003658 {

  /** Construct the sequence. */
  public A003646() {
    super(2);
    super.next();
  }

  @Override
  public Z next() {
    return Z.valueOf(RealQuadraticClassNumber.count(super.next().intValueExact(), true));
  }
}
