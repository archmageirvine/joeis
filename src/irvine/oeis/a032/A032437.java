package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a024.A024785;

/**
 * A032437 Substrings from the right are prime numbers (using only odd digits different from 5).
 * @author Georg Fischer, Gregory Morse
 */
public class A032437 extends FiniteSequence {

  /** Construct the sequence. */
  public A032437() {
    super(1, FINITE, new Z[0]);
    final A024785 seq = new A024785();
    for (Z k; (k = seq.next()) != null; ) {
      if (k.toString().matches("[1379]+")) {
        add(k);
      }
    }
  }
}
