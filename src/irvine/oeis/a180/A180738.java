package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A180738 Largest n-digit cube whose sum of digits is also a cube, or 0 if there is no such number.
 * @author Gregory Morse
 */
public class A180738 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z min = Z.TEN.pow(mN++);
    for (Z k = min.multiply(10).subtract(1).root(3); ; k = k.subtract(1)) {
      final Z cube = k.pow(3);
      if (cube.compareTo(min) < 0) {
        return Z.ZERO;
      }
      if (Predicates.CUBE.is(Functions.DIGIT_SUM.z(cube))) {
        return cube;
      }
    }
  }
}
