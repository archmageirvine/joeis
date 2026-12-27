package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A344746 a(n) = Sum_{k=1..n} d(k) * k^c(n/k), where c(n) = 1 - ceiling(n) + floor(n).
 * @author Gregory Morse
 */
public class A344746 extends LambdaSequence {

  /** Construct the sequence. */
  public A344746() {
    super(1, n -> Integers.SINGLETON.sum(1, n, k -> Functions.SIGMA0.z(k).multiply(n % k == 0 ? k : 1)));
  }
}
