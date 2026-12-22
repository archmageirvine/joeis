package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A359696 a(n) is the number of points with integer coordinates located between the x-axis and the graph of the function y = n^3 / (n^2 + x^2).
 * @author Gregory Morse
 */
public class A359696 extends LambdaSequence {

  /** Construct the sequence. */
  public A359696() {
    super(1, n -> {
      final Z ns = Z.valueOf(n).square();
      return (n <= 1000000 ? Integers.SINGLETON.sum(1, n - 1,
        k -> Functions.SQRT.z(n * n * (n - k) / k)) : Integers.SINGLETON.sum(1, n - 1,
        k -> Functions.SQRT.z(ns.multiply(n - k).divide(k)))).multiply2().add(n);
    });
  }
}
