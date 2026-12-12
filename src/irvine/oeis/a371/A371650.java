package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371650 Decimal expansion of Product_{k&gt;=0} (1 + 1/Lucas(5^k)).
 * @author Gregory Morse
 */
public class A371650 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371650() {
    super(1, reciprocals(k -> Functions.LUCAS.z(Z.FIVE.pow(k)), 0, k -> false, 1));
  }
}
