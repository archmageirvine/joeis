package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A257133 a(n) = cpg(3, n) * cpg(4, n) * ... * cpg(n, n) where cpg(m, n) is the n-th m-th-order centered polygonal number.
 * @author Gregory Morse
 */
public class A257133 extends LambdaSequence {

  /** Construct the sequence. */
  public A257133() {
    super(0, n -> Integers.SINGLETON.product(3, n, k -> Functions.TRIANGULAR.z(n - 1).multiply(k).add(1)));
  }
}
