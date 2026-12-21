package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A178168 Product of the numbers in the Collatz (3x+1) trajectory of n, including n.
 * @author Gregory Morse
 */
public class A178168 extends LambdaSequence {

  /** Construct the sequence. */
  public A178168() {
    super(1, n -> {
      Z prod = Z.ONE;
      for (Z k = Z.valueOf(n); !k.isOne(); k = Functions.COLLATZ.z(k)) {
        prod = prod.multiply(k);
      }
      return prod;
    });
  }
}
