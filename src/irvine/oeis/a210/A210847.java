package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A210847 a(n) = (3^(2*5^(n-1)) + 1)/(2*5^n), n &gt;= 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A210847 extends LambdaSequence {

  /** Construct the sequence. */
  public A210847() {
    super(1, n -> {
      final Z t = Z.FIVE.pow(n - 1);
      return Z.THREE.pow(t.multiply2()).add(1).divide(t.multiply(10));
    });
  }
}
