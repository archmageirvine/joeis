package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.cons.RapidProductExpansion;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293258 Decimal expansion of product of 1 - 4^-p over all primes p.
 * @author Gregory Morse
 */
public class A293258 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A293258() {
    super(0, reciprocalSequence(() -> new SimpleTransformSequence(new A000040(), Z.FOUR::pow), k -> true, 1));
  }
}
