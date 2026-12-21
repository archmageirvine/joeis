package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTable;

/**
 * A125080 Triangle, read by rows, defined by T(n,k) = A000108(n-k)*A001147(k)*C(n,2*k), for k=0..[n/2], n&gt;=0, where A000108 is the Catalan numbers and A001147 is the double factorials.
 * @author Gregory Morse
 */
public class A125080 extends LambdaTable {

  /** Construct the sequence. */
  public A125080() {
    super(0, 0, n -> new Integer[] {0, n / 2}, (n, k) -> Functions.CATALAN.z(n - k).multiply(Functions.MULTIFACTORIAL.z(2, 2 * k - 1)).multiply(Binomial.binomial(n, 2 * k)));
  }
}
