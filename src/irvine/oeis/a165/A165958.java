package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a114.A114514;

/**
 * A165958 The digits on a number pad from lower right to upper left.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165958 extends FiniteSequence {

  /** Construct the sequence. */
  public A165958() {
    super(1, FINITE, new Z[0]);
    final A114514 pad = new A114514();
    for (int k = pad.size(); k >= 1; --k) {
      add(pad.a(k));
    }
  }
}
