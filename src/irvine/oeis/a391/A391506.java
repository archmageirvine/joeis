package irvine.oeis.a391;

import irvine.oeis.PowerfulPartSequence;

/**
 * A391506 Coreful-bi-unitary abundant numbers: numbers k for which A363334(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A391506 extends PowerfulPartSequence {

  /** Construct the sequence. */
  public A391506() {
    super(1, new A391507());
  }
}
