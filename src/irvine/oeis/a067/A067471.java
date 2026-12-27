package irvine.oeis.a067;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A067471 n-th root of A067470(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A067471 extends FiniteSequence {

  /** Construct the sequence. */
  public A067471() {
    super(1, FINITE, new Z[0]);
    final A067470 powers = new A067470();
    for (int n = 1; n <= powers.size(); ++n) {
      add(powers.a(n).root(n));
    }
  }
}
