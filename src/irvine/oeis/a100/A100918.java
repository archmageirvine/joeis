package irvine.oeis.a100;

import irvine.oeis.QuotientSequence;
import irvine.oeis.a077.A077175;
import irvine.oeis.a077.A077176;

/**
 * A100918 A077175(n) / A077176(n).
 * @author Gregory Morse
 */
public class A100918 extends QuotientSequence {

  /** Construct the sequence. */
  public A100918() {
    super(1, new A077175(), new A077176());
  }
}
