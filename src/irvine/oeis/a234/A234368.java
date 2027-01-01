package irvine.oeis.a234;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A234368 Floor(AGM(1, Fibonacci(n))), where AGM denotes the arithmetic-geometric mean.
 * @author Gregory Morse
 */
public class A234368 extends LambdaSequence {

  /** Construct the sequence. */
  public A234368() {
    super(1, n -> n <= 2 ? Z.ONE : CR.ONE.agm(CR.valueOf(Functions.FIBONACCI.z(n))).floor());
  }
}
