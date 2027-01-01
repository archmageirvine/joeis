package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132009 a(1) = 1; for n&gt;=2, a(n) = n-th positive integer which is coprime to the largest prime divisor of n.
 * @author Gregory Morse
 */
public class A132009 extends LambdaSequence {

  /** Construct the sequence. */
  public A132009() {
    super(1, n -> n == 1 ? Z.ONE : Z.valueOf(n).add((n - 1) / (Functions.GPF.l(n) - 1)));
  }
}
