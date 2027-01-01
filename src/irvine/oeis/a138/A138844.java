package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138844 Concatenation of initial and final digits of n-th positive Fibonacci number.
 * @author Gregory Morse
 */
public class A138844 extends LambdaSequence {

  /** Construct the sequence. */
  public A138844() {
    super(1, n -> {
      final String s = Functions.FIBONACCI.z(n).toString();
      return Z.valueOf(10L * (s.charAt(0) - '0') + s.charAt(s.length() - 1) - '0');
    });
  }
}
