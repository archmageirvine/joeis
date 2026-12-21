package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A220145 The Collatz (3x+1) iteration mod 2 with bits combined.
 * @author Gregory Morse
 */
public class A220145 extends LambdaSequence {

  /** Construct the sequence. */
  public A220145() {
    super(1, n -> {
      final StringBuilder bits = new StringBuilder();
      for (Z k = Z.valueOf(n); !k.isOne(); k = Functions.COLLATZ.z(k)) {
        bits.append(k.isEven() ? '0' : '1');
      }
      return new Z(bits.append('1').reverse().toString());
    });
  }
}
