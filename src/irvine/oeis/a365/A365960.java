package irvine.oeis.a365;

import java.util.Arrays;

import irvine.math.lattice.EisensteinSpiralGeometry;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A365960 Sum of the 6 nearest neighbors of n in a hexagonal spiral with positive integers.
 * @author Gregory Morse
 */
public class A365960 extends LambdaSequence {

  /** Construct the sequence. */
  public A365960() {
    super(1, n -> Z.valueOf(Arrays.stream(EisensteinSpiralGeometry.neighbors(n - 1)).sum()).add(6));
  }
}
