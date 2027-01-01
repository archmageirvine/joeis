package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.a378.A378442;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A327393 Maximum stable divisor of n.
 * @author Gregory Morse
 */
public class A327393 extends DivisorFoldSequence {

  private A327393(final A378442 s) {
    super(1, Z.ZERO, Z::max, (n, d) -> s.a(d).isOne() ? d : Z.ZERO);
  }

  /** Construct the sequence. */
  public A327393() {
    this(new A378442());
  }
}
