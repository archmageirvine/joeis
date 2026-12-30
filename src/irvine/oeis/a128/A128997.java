package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005420;
import irvine.oeis.a063.A063670;

/**
 * A128997 indices k such that A063670(k) differs from A005420(k).
 * @author Gregory Morse
 */
public class A128997 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A128997() {
    super(1, 2, new Combiner(new A063670().skip(2), new A005420(), Z::subtract), k -> !k.isZero());
  }
}
