package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A129711 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and starting with exactly k 01's (0&lt;=k&lt;=floor(n/2)). A Fibonacci binary word is a binary word having no 00 subword.
 * @author Gregory Morse
 */
public class A129711 extends LambdaTable {

  /** Construct the sequence. */
  public A129711() {
    super(0, 0, n -> new Integer[] {0, n / 2}, A129711::count);
  }

  private static Z count(final int n, final int k) {
    final Z atLeast = Functions.FIBONACCI.z(n - 2 * k + 2);
    return n >= 2 * (k + 1) ? atLeast.subtract(Functions.FIBONACCI.z(n - 2 * k)) : atLeast;
  }
}
