package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a092.A092693;

/**
 * A286265 Totient abundant numbers: numbers k such that A092693(k) &gt; k.
 * @author Gregory Morse
 */
public class A286265 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A286265() {
    super(1, 1, new A092693(), (k, n) -> n.compareTo(Z.valueOf(k)) > 0);
  }
}
