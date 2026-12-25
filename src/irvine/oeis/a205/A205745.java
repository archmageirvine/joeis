package irvine.oeis.a205;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A205745 a(n) = card { d | d*p = n, d odd, p prime }.
 * @author Gregory Morse
 */
public class A205745 extends LambdaSequence {

  /** Construct the sequence. */
  public A205745() {
    super(1, n -> (n & 1) == 0 ? Z.valueOf(n % 4 / 2) : Functions.OMEGA.z(n));
  }
}
