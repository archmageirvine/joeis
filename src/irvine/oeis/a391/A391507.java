package irvine.oeis.a391;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.a363.A363334;

/**
 * A391507 Primitive coreful-bi-unitary abundant numbers: powerful numbers k for which A363334(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A391507 extends FilterSequence {

  private static final A363334 SUM = new A363334();

  /** Construct the sequence. */
  public A391507() {
    super(1, new A001694(), n -> SUM.a(n).compareTo(n.multiply2()) > 0);
  }
}
