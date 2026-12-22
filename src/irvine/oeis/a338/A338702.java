package irvine.oeis.a338;

import irvine.oeis.InverseSequence;
import irvine.oeis.a060.A060681;

/**
 * A338702 a(n) is the least k such that A060681(k) = n.
 * @author Gregory Morse
 */
public class A338702 extends InverseSequence {

  /** Construct the sequence. */
  public A338702() {
    super(0, 0, new A060681(), 1);
  }
}
