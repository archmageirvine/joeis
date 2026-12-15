package irvine.oeis.a120;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A120569 Number of isosceles triangles with integer sides and inradius n.
 * @author Gregory Morse
 */
public class A120569 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    // Repeated tangent length x and third length z satisfy
    // (x^2 - n^2)z = 2 n^2 x. Thus x - n is a positive divisor of 2 n^3.
    final Z n = Z.valueOf(++mN);
    final Z square = n.square();
    long count = 0;
    for (final Z d : Jaguar.factor(square.multiply(n).multiply2()).divisors()) {
      final Z x = d.add(n);
      if (square.multiply2().multiply(x).mod(x.square().subtract(square)).isZero()) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
