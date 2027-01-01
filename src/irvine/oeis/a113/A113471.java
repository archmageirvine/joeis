package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A113471 Lucas(k)/(3k) for k = 2*3^n, where Lucas(k) is k-th Lucas number (A000032).
 * @author Gregory Morse
 */
public class A113471 extends LambdaSequence {

  /** Construct the sequence. */
  public A113471() {
    super(1, n -> {
      final Z k = Z.THREE.pow(n).multiply2();
      return Functions.LUCAS.z(k).divide(k.multiply(3));
    });
  }
}
