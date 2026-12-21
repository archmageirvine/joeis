package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTable;

/**
 * A177815 Triangle read by rows: binomial(n, m^3).
 * @author Gregory Morse
 */
public class A177815 extends LambdaTable {

  /** Construct the sequence. */
  public A177815() {
    super(0, 0, n -> new Integer[] {0, Functions.CBRT.i(n)}, (n, k) -> Binomial.binomial(n, k * k * k));
  }
}
