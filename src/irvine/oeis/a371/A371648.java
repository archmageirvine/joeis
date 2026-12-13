package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371648 Decimal expansion of Product_{k&gt;=0} (1 + 1/Fibonacci(5^k)).
 * @author Gregory Morse
 */
public class A371648 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371648() {
    super(1, reciprocals(k -> Functions.FIBONACCI.z(Z.FIVE.pow(k)), 0, k -> false, 1));
  }
}
