package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a255.A255678;

/**
 * A260214 a(n) is the first triangular number whose decimal representation uses n distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A260214 extends FiniteSequence {

  /** Construct the sequence. */
  public A260214() {
    super(1, FINITE, new Z[0]);
    final A255678 seq = new A255678();
    for (Z k; (k = seq.next()) != null; ) {
      add(Functions.TRIANGULAR.z(k));
    }
  }
}
