package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a092.A092697;

/**
 * A094224 Number of digits in the least n-parasitic number &gt; 0.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A094224 extends FiniteSequence {

  /** Construct the sequence. */
  public A094224() {
    super(1, FINITE, new Z[0]);
    final A092697 seq = new A092697();
    Z t;
    while ((t = seq.next()) != null) {
      add(Functions.DIGIT_LENGTH.z(t));
    }
  }
}
