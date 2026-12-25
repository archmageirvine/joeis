package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A177809 Symmetrical sequence:Binomial(n,5*m).
 * @author Gregory Morse
 */
public class A177809 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A177809() {
    super(0, 0, 5, 0, n -> Math.floorDiv(n, 5), (n, m) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.FIVE.multiply(m)));
  }
}
