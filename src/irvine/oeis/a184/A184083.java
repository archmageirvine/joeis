package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.cons.RapidProductExpansion;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A184083 Decimal expansion of product_{p=primes} (1+1/2^p).
 * @author Gregory Morse
 */
public class A184083 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A184083() {
    super(1, reciprocalSequence(() -> new SimpleTransformSequence(new A000040(), Z.TWO::pow), k -> false, 1));
  }
}
