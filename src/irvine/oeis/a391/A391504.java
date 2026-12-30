package irvine.oeis.a391;

import irvine.oeis.PowerfulPartSequence;

/**
 * A391504 Coreful-infinitary abundant numbers: numbers k for which A363331(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A391504 extends PowerfulPartSequence {

  /** Construct the sequence. */
  public A391504() {
    super(1, new A391505());
  }
}
