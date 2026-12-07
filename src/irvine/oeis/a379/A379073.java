package irvine.oeis.a379;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a377.A377091;

/**
 * A379073 Indices k such that A377091(k) &lt;= 0.
 * @author Gregory Morse
 */
public class A379073 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379073() {
    super(1, 0, new A377091(), k -> k.signum() <= 0);
  }
}
