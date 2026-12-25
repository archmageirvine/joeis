package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A334781 Array read by antidiagonals: T(n,k) = Sum_{i=1..n} binomial(1+i,2)^k.
 * @author Gregory Morse
 */
public class A334781 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A334781() {
    super(0, 0, 0, -1, (n, k) -> Integers.SINGLETON.sum(1, n, i -> Functions.BINOMIAL.z(Z.ONE.add(i), Z.TWO).pow(k)));
  }
}
