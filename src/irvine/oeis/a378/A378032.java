package irvine.oeis.a378;

import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a000.A000040;

/**
 * A378032 a(1) = a(2) = 1; a(n&gt;2) is the greatest nonsquarefree number &lt; prime(n).
 * @author Gregory Morse
 */
public class A378032 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A378032() {
    super(1, new A378033(), new A000040());
  }
}
