package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A176404 Semiprimes == -+1 (mod 8).
 * @author Gregory Morse
 */
public class A176404 extends FilterSequence {

  /** Construct the sequence. */
  public A176404() {
    super(1, new A001358(), n -> n.mod(8) == 1 || n.mod(8) == 7);
  }
}
