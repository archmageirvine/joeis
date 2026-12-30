package irvine.oeis.a391;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.a363.A363331;

/**
 * A391505 Primitive coreful-infinitary abundant numbers: powerful numbers k for which A363331(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A391505 extends FilterSequence {

  private static final A363331 SUM = new A363331();

  /** Construct the sequence. */
  public A391505() {
    super(1, new A001694(), n -> SUM.a(n).compareTo(n.multiply2()) > 0);
  }
}
