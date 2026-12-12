package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.cons.RapidProductExpansion;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A184085 Decimal expansion of Product_{p=primes} (1-1/(2^p-1)).
 * @author Gregory Morse
 */
public class A184085 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A184085() {
    super(0, reciprocalSequence(() -> new SimpleTransformSequence(new A000040(), p -> Z.TWO.pow(p).subtract(1)), k -> true, 1));
  }
}
