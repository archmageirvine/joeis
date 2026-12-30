package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a088.A088897;

/**
 * A302829 a(n) is the number of lattice points in a Cartesian grid between a circle of radius n and an inscribed square whose vertices lie on the coordinate axes.
 * @author Gregory Morse
 */
public class A302829 extends LambdaSequence {

  /** Construct the sequence. */
  public A302829() {
    super(1, n -> {
      final Z disk = A088897.count(Math.toIntExact(n), Math.toIntExact(n), true);
      // The four vertices of the diamond are not in the open disk.
      return disk.subtract(Z.valueOf(n).multiply(n + 1).multiply2()).add(3);
    });
  }
}
