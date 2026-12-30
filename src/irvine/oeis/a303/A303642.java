package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a088.A088897;

/**
 * A303642 a(n) is the number of lattice points in Cartesian grid between circle of radius n and its inscribed square. The sides of the square are parallel to coordinate axes.
 * @author Gregory Morse
 */
public class A303642 extends LambdaSequence {

  /** Construct the sequence. */
  public A303642() {
    super(1, n -> {
      final Z disk = A088897.count(Math.toIntExact(n), Math.toIntExact(n), true);
      final Z radius = Z.valueOf(n).square().divide2().sqrt();
      return disk.subtract(radius.multiply2().add(1).square());
    });
  }
}
