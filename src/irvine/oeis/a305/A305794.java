package irvine.oeis.a305;

import irvine.oeis.a286.A286622;

/**
 * A305794 a(n) = Product_{d|n, d&gt;1} prime(A286622(d)-1).
 * @author Gregory Morse
 */
public class A305794 extends A305792 {

  /** Construct the sequence. */
  public A305794() {
    super(new A286622().skip(), false);
  }
}
