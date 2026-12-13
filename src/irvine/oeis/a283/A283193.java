package irvine.oeis.a283;

import irvine.math.z.Z;

/**
 * A283193 a(n) = CarrylessSum{k=1..n} A283192(k), where CarrylessSum is the analog of summation for carryless addition.
 * @author Gregory Morse
 */
public class A283193 extends A283192 {

  @Override
  public Z next() {
    super.next();
    return partialSum();
  }
}
