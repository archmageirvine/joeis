package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A172145 Smallest Fibonacci numbers with Factor 3^n.
 * @author Gregory Morse
 */
public class A172145 extends LambdaSequence {

  /** Construct the sequence. */
  public A172145() {
    super(1, n -> n == 1 ? Z.ONE : Functions.FIBONACCI.z(Z.THREE.pow(n - 2).multiply(4)));
  }
}
