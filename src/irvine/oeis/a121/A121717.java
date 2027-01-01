package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A121717 Numbers m such that A121711(m) &lt;= m.
 * @author Gregory Morse
 */
public class A121717 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A121717() {
    super(1, 1, new A121711(), (k, v) -> v.compareTo(Z.valueOf(k)) <= 0);
  }
}
