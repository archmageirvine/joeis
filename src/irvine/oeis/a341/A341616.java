package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A341616 Table read by ascending antidiagonals: T(n,j) = Fibonacci(n)*Lucas(n+j), product of the n-th term in the Fibonacci sequence (with F(1)=1 and F(2)=1) and the (n+j)-th term in the Lucas sequence (with L(1)=1 and L(2)=3 and j=0,1,2,...).
 * @author Gregory Morse
 */
public class A341616 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A341616() {
    super(1, 1, 0, 1, (n, j) -> Functions.FIBONACCI.z(n).multiply(Functions.LUCAS.z(Z.valueOf(n).add(j))));
  }
}
