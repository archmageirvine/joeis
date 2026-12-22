package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129730 Upper limit palindromic complexity sequence involving Fibonacci numbers.
 * @author Gregory Morse
 */
public class A129730 extends LambdaSequence {

  /** Construct the sequence. */
  public A129730() {
    super(1, n ->
      new Q(Functions.FIBONACCI.z(Z.valueOf(n).add(1).add(new Q(Z.valueOf(n).add(1), 4).floor()))
        .multiply(16), Z.valueOf(n).add(1)).ceiling());
  }
}
