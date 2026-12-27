package irvine.oeis.a121;

import irvine.oeis.a173.A173217;

/**
 * A121251 Number of labeled graphs without isolated vertices and with n edges.
 * @author Gregory Morse
 */
public class A121251 extends A173217 {

  /** Construct the sequence. */
  public A121251() {
    super(j -> j * (j - 1) / 2, 1);
  }
}
