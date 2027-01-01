package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A101385 Array read by antidiagonals: T(n,k) = variant of Knuth's Fibonacci (or circle) product of n and k (A101330).
 * @author Gregory Morse
 */
public class A101385 extends LambdaTriangle {

  static Z product(final long n, final long m) {
    final Z a = Zeckendorf.encode(Z.valueOf(n));
    final Z b = Zeckendorf.encode(Z.valueOf(m));
    return Zeckendorf.indices(a).mapToObj(i -> Zeckendorf.indices(b)
      .mapToObj(j -> Functions.FIBONACCI.z((long) i * j)).reduce(Z.ZERO, Z::add)).reduce(Z.ZERO, Z::add);
  }

  /** Construct the sequence. */
  public A101385() {
    super(1, (n, k) -> product(n - k + 1, k + 1));
  }
}
