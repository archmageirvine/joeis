package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a072.A072911;

/**
 * A349307 Numbers k such that A072911(k) = A072911(k+1) &gt; 1.
 * @author Gregory Morse
 */
public class A349307 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349307() {
    super(1, 1, new Combiner(1, new A072911(), new A072911().skip(1), (u, v) -> u.equals(v) && u
            .compareTo(Z.valueOf(1)) > 0 ? Z.ONE : Z.ZERO), 1);
  }
}
