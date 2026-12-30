package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A257132 a(n) = cpg(n, 3) * cpg(n, 4) * ... * cpg(n, n) where cpg(n, m) is the m-th n-th-order centered polygonal number.
 * @author Gregory Morse
 */
public class A257132 extends LambdaSequence {

  /** Construct the sequence. */
  public A257132() {
    super(0, n -> Integers.SINGLETON.product(3, n, k -> Functions.TRIANGULAR.z(k - 1).multiply(n).add(1)));
  }
}
