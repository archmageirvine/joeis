package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A101690 Decimal expansion of the unique real number x whose Engel expansion is the Lucas sequence.
 * @author Gregory Morse
 */
public class A101690 extends RapidRationalSum {

  /** Construct the sequence. */
  public A101690() {
    super(1, 1, 3, k -> {
      Z prod = Z.ONE;
      for (int j = 1; j <= k; ++j) {
        prod = prod.multiply(Functions.LUCAS.z(j));
      }
      return new Q(1, prod);
    });
  }
}
