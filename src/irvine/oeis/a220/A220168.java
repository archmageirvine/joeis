package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A220168 Numbers k that divide Fibonacci(k+2).
 * @author Gregory Morse
 */
public class A220168 extends FilterSequence {

  /** Construct the sequence. */
  public A220168() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.FIBONACCI.z(n.add(2)).mod(n).equals(Z.valueOf(0)));
  }
}
