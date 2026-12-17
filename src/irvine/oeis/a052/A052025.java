package irvine.oeis.a052;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a020.A020994;

/**
 * A052025 Every prefix (or suffix) of palindromic prime a(n) is prime (right/left-truncatable).
 * @author Georg Fischer, Gregory Morse
 */
public class A052025 extends FiniteSequence {

  /** Construct the sequence. */
  public A052025() {
    super(1, FINITE, new Z[0]);
    final A020994 seq = new A020994();
    for (Z k; (k = seq.next()) != null; ) {
      if (Functions.REVERSE.z(k).equals(k)) {
        add(k);
      }
    }
  }
}
