package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A143175 a(n)=|A143174(n+1)-A143174(n)|.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A143175 extends FiniteSequence {

  /** Construct the sequence. */
  public A143175() {
    super(1, FINITE, new Z[0]);
    final A143174 seq = new A143174();
    for (int k = 2; k <= seq.size(); ++k) {
      add(seq.a(k).subtract(seq.a(k - 1)).abs());
    }
  }
}
