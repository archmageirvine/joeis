package irvine.oeis.a049;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A049292 Number of subgroups of index n in fundamental group of a closed surface of characteristic -3.
 * @author Gregory Morse
 */
public class A049292 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A049292() {
    super(1, (n, sum) -> {
      // Frobenius character sum for Euler characteristic -3.
      final Z f = Functions.FACTORIAL.z(n);
      return IntegerPartition.iterate(n, Z.ZERO, (s, p) -> s.add(f.divide(IntegerPartition.numStandardYoungTableaux(p)).pow(3)));
    });
  }
}
