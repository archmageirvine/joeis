package irvine.oeis.a307;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A307609 Number of partitions of n^3 into consecutive positive cubes.
 * @author Gregory Morse
 */
public class A307609 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z cube = Z.valueOf(++mN).pow(3);
    final Z bound = cube.sqrt();
    int total = 0;
    for (final Z d : Jaguar.factor(cube).divisorsSorted()) {
      if (d.compareTo(bound) > 0) {
        break;
      }
      final Z e = cube.divide(d);
      // The sum of cubes is the difference of two squared triangular numbers.
      if (d.isEven() == e.isEven()
        && e.subtract(d).multiply(4).add(1).isSquare()
        && e.add(d).multiply(4).add(1).isSquare()) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }
}
