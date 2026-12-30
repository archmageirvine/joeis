package irvine.oeis.a005;

import irvine.oeis.FilterSequence;

/**
 * A005944 Theta series of 18-dimensional lattice associated with Sp_4(4), with det 1024 and minimal norm 4.
 * @author Gregory Morse
 */
public class A005944 extends FilterSequence {

  /** Construct the sequence. */
  public A005944() {
    super(0, new A005950(), (n, k) -> (n & 1) == 0);
  }
}
