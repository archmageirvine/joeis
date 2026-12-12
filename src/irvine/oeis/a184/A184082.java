package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.cons.RapidProductExpansion;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A184082 Decimal expansion of Product_{p=primes} (1-1/2^p).
 * @author Gregory Morse
 */
public class A184082 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A184082() {
    super(0, reciprocalSequence(() -> new SimpleTransformSequence(new A000040(), Z.TWO::pow), k -> true, 1));
  }
}
