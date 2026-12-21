package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTable;

/**
 * A177812 Triangular array read by rows: binomial(n,k^2), k=0..floor(sqrt(n)).
 * @author Gregory Morse
 */
public class A177812 extends LambdaTable {

  /** Construct the sequence. */
  public A177812() {
    super(0, 0, n -> new Integer[] {0, Functions.SQRT.i(n)}, (n, k) -> Binomial.binomial(n, k * k));
  }
}
