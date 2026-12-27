package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A156069 a(n) = A156071(n)/n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A156069 extends FiniteSequence {

  /** Construct the sequence. */
  public A156069() {
    super(1, FINITE, new Z[0]);
    final A156071 seq = new A156071();
    for (int n = 1; n <= seq.size(); ++n) {
      add(seq.a(n).divide(n));
    }
  }
}
