package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111119 a(n) = Product_{1&lt;=k&lt;=n, GCD(k,n)=1} F(k), where F(k) is the k-th Fibonacci number.
 * @author Gregory Morse
 */
public class A111119 extends LambdaSequence {

  /** Construct the sequence. */
  public A111119() {
    super(1, n ->
      Integers.SINGLETON.product(1, n, k -> Functions.GCD.z(Z.valueOf(n),
        Z.valueOf(k)).equals(Z.ONE) ? Functions.FIBONACCI.z(k) : Z.ONE));
  }
}
