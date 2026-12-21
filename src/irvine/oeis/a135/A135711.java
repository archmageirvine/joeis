package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A135711 Minimal perimeter of a polyhex with n cells.
 * @author Gregory Morse
 */
public class A135711 extends LambdaSequence {

  /** Construct the sequence. */
  public A135711() {
    super(1, n ->
      Functions.SQRT.z(Z.THREE.multiply(n).subtract(1).multiply(Z.ONE.shiftLeft(2))).add(1)
        .multiply(Z.ONE.shiftLeft(1)));
  }
}
